package com.banqtech.model.carnet.forum;
import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.warehouse.WareHouseCoreSQL;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public class ForumCategoryCoreSQL implements ForumCategoryCore{
    private JdbcTemplate template;
    public ForumCategoryCoreSQL(JdbcTemplate template){
        this.template = template;
    }
    @Override
    public boolean add(ForumCategory fc) {
        try{
            String SQL = """
                insert into carnet_forum_category(cat_name_kz,cat_name_ru,cat_name_en)
                values(?,?,?)
                """;
            if(!fc.getCatNameKz().isBlank() && !fc.getCatNameRu().isBlank() && !fc.getCatNameRu().isBlank()){
                this.template.update(SQL,new Object[]{fc.getCatNameKz(),fc.getCatNameRu(),fc.getCatNameEn()});
            }
            return false;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(ForumCategory fc) {
        try{
            String SQL = """
                update carnet_forum_category set cat_name_kz = ?, cat_name_ru = ?, cat_name_en = ?
                where cat_id = ?
                """;
            if(!fc.getCatNameKz().isBlank() && !fc.getCatNameRu().isBlank() && !fc.getCatNameRu().isBlank()){
                this.template.update(SQL,new Object[]{fc.getCatNameKz(),fc.getCatNameRu(),fc.getCatNameEn(),fc.getCatId()});
            }
            return false;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(long Id) {
        return false;
    }

    @Override
    public ClientList list(ForumFilter filter) {
        try{
            String SQL = """
                    select
                        c.cat_id as catId,   
                        IFNULL((select count(title_id) from carnet_forum_title 
                        where cat_id = c.cat_id group by cat_id),0) as titleCount,   
                        c.cat_name_kz as catNameKz,c.cat_name_ru as catNameRu,c.cat_name_en as catNameEn   
                    from carnet_forum_category c  
                """;
            String defaultFilter = null;
            Object[] defaultP = null;
            return doFilter(filter,defaultFilter,defaultP,SQL);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    public ClientList doFilter(ForumFilter rfilter, String defaultFilter, Object[] defaultP , String mainSQL)throws Exception {
        Object[] t = defaultP==null ? new Object[]{} : defaultP;
        String mainFilter = "%"+rfilter.getFilter()+"%";
        if(!rfilter.getFilter().isBlank()){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and ( 
                            upper(c.cat_name_kz) like upper(%s) or upper(c.cat_name_ru) like upper(%s) or upper(c.cat_name_en) like upper(%s) 
                        ) 
                """;
            }else{
                defaultFilter = """
                        where  
                            upper(c.cat_name_kz) like upper(%s) or upper(c.cat_name_ru) like upper(%s) or upper(c.cat_name_en) like upper(%s)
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
        mainSQL = mainSQL + " group by cat_id order by cat_id desc limit ? , ? ";
        t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{(rfilter.getCurrentPage()-1)* rfilter.getPerPage(),rfilter.getPerPage()});
        List list = template.query(mainSQL,new BeanPropertyRowMapper(ForumCategory.class),t);
        return new ClientList(list,recordCount);
    }

    @Override
    public ForumCategory current(long id) {
        try{
            String SQL = """
                    select
                        c.cat_id as catId,   
                        c.cat_name_kz as catNameKz,c.cat_name_ru as catNameRu,c.cat_name_en as catNameEn   
                    from carnet_forum_category c where c.cat_id = ?  
                """;
            return this.template.queryForObject(SQL,new BeanPropertyRowMapper<>(ForumCategory.class),new Object[]{id});
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
