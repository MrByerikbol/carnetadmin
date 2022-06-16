package com.banqtech.model.carnet.news;
import com.banqtech.exception.bay.MyFileNotFoundException;
import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.warehouse.WareHouseCoreSQL;
import com.banqtech.service.core.FileStorageService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.List;
public class NewsCoreSQL implements NewsCore{
    private JdbcTemplate template;
    FileStorageService fileService;
    public NewsCoreSQL(JdbcTemplate template,FileStorageService fileService){
        this.template = template;
        this.fileService = fileService;
    }
    public NewsCoreSQL(JdbcTemplate template){
        this.template = template;
    }
    @Override
    public boolean add(News n) {
        try{
            String SQL = """
                    insert into carnet_news(
                        news_name_kz,news_name_ru,news_name_en,news_desc_kz,news_desc_ru,news_desc_en,news_more_kz,news_more_ru,news_more_en,
                        image_path   
                    )values(
                        ?,?,?,?,?,?,?,?,?,?
                    )
                """;
            this.template.update(SQL,
                    new Object[]{
                            n.getNewsNameKz(),n.getNewsNameRu(),n.getNewsNameEn(),
                            n.getNewsDescKz(),n.getNewsDescRu(),n.getNewsDescEn(),
                            n.getNewsMoreKz(),n.getNewsMoreRu(),n.getNewsMoreEn(),n.getImagePath()
                    }
            );
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public News current(long newsId) {
        try{
            String SQL = """
                    select
                        news_id as newsId,      
                        news_name_kz as newsNameKz,news_name_ru as newsNameRu,news_name_en as newsNameEn,
                        news_desc_kz as newsDescKz,news_desc_ru as newsDescRu,news_desc_en as newsDescEn,
                        news_more_kz as newsMoreKz,news_more_ru as newsMoreRu,news_more_en as newsMoreEn,
                        image_path as imagePath   
                    from carnet_news where news_id = ?
                """;
            News c = this.template.queryForObject(SQL,
                new BeanPropertyRowMapper<>(News.class),
                new Object[]{newsId}
            );
            return c;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    @Override
    public boolean update(News n) {
        try{
            String SQL = """
                    update carnet_news set 
                        news_name_kz = ? ,news_name_ru = ?,news_name_en = ?,news_desc_kz = ?,
                        news_desc_ru = ?,news_desc_en = ?,news_more_kz = ?,news_more_ru = ?,news_more_en = ?,
                        image_path = ? where news_id = ?   
                    
                """;
            this.template.update(SQL,
                    new Object[]{
                            n.getNewsNameKz(),n.getNewsNameRu(),n.getNewsNameEn(),
                            n.getNewsDescKz(),n.getNewsDescRu(),n.getNewsDescEn(),
                            n.getNewsMoreKz(),n.getNewsMoreRu(),n.getNewsMoreEn(),n.getImagePath(),
                            n.getNewsId()
                    }
            );
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long id) {
        try{
            boolean result = delNewsImage(id);
            if(result){
                String SQL = """
                    delete from carnet_news where news_id = ?
                    """;
                this.template.update(SQL,new Object[]{id});
                return true;
            }
            return false;

        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ClientList list(NewsFilter filter) {
        try{
            String SQL = """
                    select
                        news_id as newsId,      
                        news_name_kz as newsNameKz,news_name_ru as newsNameRu,news_name_en as newsNameEn,
                        news_desc_kz as newsDescKz,news_desc_ru as newsDescRu,news_desc_en as newsDescEn,
                        news_more_kz as newsMoreKz,news_more_ru as newsMoreRu,news_more_en as newsMoreEn,
                        image_path as imagePath   
                    from carnet_news  
                """;
            String defaultFilter = null;
            Object[] defaultP = null;
            return doFilter(filter,defaultFilter,defaultP,SQL);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public ClientList doFilter(NewsFilter rfilter, String defaultFilter, Object[] defaultP , String mainSQL)throws Exception {
        Object[] t = defaultP==null ? new Object[]{} : defaultP;

        String mainFilter = "%"+rfilter.getFilter()+"%";
        if(!rfilter.getFilter().isBlank()){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and ( 
                            upper(news_name_kz) like upper(%s) or upper(news_name_ru) like upper(%s) or upper(news_name_en) like upper(%s) 
                        ) 
                """;
            }else{
                defaultFilter = """
                        where  
                            upper(news_name_kz) like upper(%s) or upper(news_name_ru) like upper(%s) or upper(news_name_en) like upper(%s)
                """;
            }
            defaultFilter=String.format(defaultFilter,"?","?","?");
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{mainFilter,mainFilter,mainFilter});
        }

        mainSQL = defaultFilter !=null ? mainSQL + defaultFilter : mainSQL;
        String countSQL = """
                    select count(*) from (%s) t 
                """;
        long recordCount = template.queryForObject(String.format(countSQL,mainSQL),Long.class,t);
        mainSQL = mainSQL + " group by news_id order by news_id desc limit ? , ? ";
        //System.out.println(rfilter.getCurrentPage() + " "+rfilter.getPerPage());
        t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{(rfilter.getCurrentPage()-1)* rfilter.getPerPage(),rfilter.getPerPage()});
        List list = template.query(mainSQL,new BeanPropertyRowMapper(News.class),t);
        //System.out.println(new ObjectMapper().writeValueAsString(list));
        return new ClientList(list,recordCount);
    }
    @Override
    public Resource loadFileAsResource(long newsId) {
        try {
            String imageQuery = " select image_path from carnet_news where news_id = ? ";
            String fileName = this.template.queryForObject(imageQuery ,String.class,new Object[] {newsId});
            Resource resource = fileService.loadFileAsResource(fileName);
            if(resource.exists()) {
                return resource;
            } else {
                throw new MyFileNotFoundException("file taua almadih goy " + fileName);
            }
        } catch (Exception ex) {
            throw new MyFileNotFoundException("File taua almadih " , ex);
        }
    }
    @Override
    public boolean delNewsImage(long newsId){
        String imagePathSQL = """
                select image_path from carnet_news where news_id = ?
                """;
        String imagePath = this.template.queryForObject(imagePathSQL,String.class,new Object[]{newsId});
        if(imagePath!=null && !imagePath.isBlank()){
            boolean result = fileService.deleteFile(imagePath);
            if (result){
                String SQL = """
                update carnet_news set image_path = ? where news_id = ?
                """;
                this.template.update(SQL,new Object[]{"",newsId});
                return true;
            }
        }
        return false;
    }
}
