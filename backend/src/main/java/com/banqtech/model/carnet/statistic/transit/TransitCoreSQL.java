package com.banqtech.model.carnet.statistic.transit;
import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.warehouse.WareHouse;
import com.banqtech.model.carnet.warehouse.WareHouseCoreSQL;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
public class TransitCoreSQL implements TransitCore{
    private JdbcTemplate template;
    public TransitCoreSQL(JdbcTemplate template){
        this.template = template;
    }
    @Override
    public boolean add(Transit t) {
        try{
            String SQL = """
                    insert into carnet_transit (
                    	transit_name_kz,transit_name_ru,transit_name_en,
                    	transit_value,title_id,year_id,measure_id
                    ) values(?,?,?,?,?,?,?)
                """;
            template.update(SQL,new Object[]{
                t.getTransitNameKz(),t.getTransitNameRu(),t.getTransitNameEn(),
                t.getTransitValue(),t.getTitleId(),t.getYearId(),t.getMeasureId()
            });
            return true;
        }catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Transit t) {
        String SQL = """
                    update carnet_transit set 
                    	transit_name_kz = ?,transit_name_ru = ?,transit_name_en = ?,
                    	transit_value = ?,title_id = ?,year_id = ?,measure_id = ?
                    where transit_id = ?
                """;
        template.update(SQL,new Object[]{
                t.getTransitNameKz(),t.getTransitNameRu(),t.getTransitNameEn(),
                t.getTransitValue(),t.getTitleId(),t.getYearId(),t.getMeasureId(),
                t.getTransitId()
        });
        return true;
    }

    @Override
    public boolean delete(long id) {
        try{
            String SQL = """
                        delete from carnet_transit where transit_id = ?
                    """;
            this.template.update(SQL,new Object[]{id});
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public ClientList list(TransitFilter filter){
        try{
            String SQL = """
                        select\s
                            t.transit_id as transitId,
                            t.transit_name_kz as transitNameKz,
                            t.transit_name_ru as transitNameRu,
                            t.transit_name_en as transitNameEn,
                            y.year_val  as yearValue,
                            t.transit_value as transitValue,
                            m.measure_name_ru as measureName
                        from\s
                        carnet_transit t
                        left join carnet_rep_year y on t.year_id = y.year_id\s
                        left join carnet_statistic_title st on st.title_id = t.title_id\s
                        left join carnet_transit_measure m on t.measure_id = m.measure_id\s
                    """;
            String defaultFilter = null;
            Object[] defaultP = null;
            return doFilter(filter,defaultFilter,defaultP,SQL);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public ClientList doFilter(TransitFilter rfilter, String defaultFilter, Object[] defaultP , String mainSQL) {
        Object[] t = defaultP==null ? new Object[]{} : defaultP;
        long titleId = rfilter.getTitleId();
        if(titleId>0){
            if(defaultFilter!=null){
                defaultFilter = """
                          and t.title_id = ? 
                        """;
            }else{
                defaultFilter = """
                          where t.title_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{titleId});
        }
        long yearId = rfilter.getYearId();
        if(yearId>0){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and t.year_id = ? 
                        """;
            }else{
                defaultFilter = """
                        where t.year_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{yearId});
        }
        long measureId = rfilter.getMeasureId();
        if(measureId>0){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and t.measure_id = ? 
                        """;
            }else{
                defaultFilter = """
                        where t.measure_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{measureId});
        }
        String mainFilter = "%"+rfilter.getFilter()+"%";
        if(!rfilter.getFilter().isBlank()){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and ( 
                            upper(transit_name_kz) like upper(%s) or upper(transit_name_ru) like upper(%s) or upper(transit_name_en) like upper(%s)
                        ) 
                """;
            }else{
                defaultFilter = """
                        where  
                           upper(transit_name_kz) like upper(%s) or upper(transit_name_ru) like upper(%s) or upper(transit_name_en) like upper(%s)
                """;
            }
            defaultFilter=String.format(defaultFilter,"?","?","?");
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{mainFilter,mainFilter,mainFilter,});
        }
        mainSQL = defaultFilter !=null ? mainSQL + defaultFilter : mainSQL;
        String countSQL = """
                    select count(*) from (%s) t 
                """;
        long recordCount = template.queryForObject(String.format(countSQL,mainSQL),Long.class,t);
        mainSQL = mainSQL + " group by t.transit_id order by t.year_id desc limit ? , ? ";

        t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{(rfilter.getCurrentPage()-1)* rfilter.getPerPage(),rfilter.getPerPage()});
        List list = template.query(mainSQL,new BeanPropertyRowMapper(Transit.class),t);
        return new ClientList(list,recordCount);
    }
    @Override
    public Transit current(long id) {
        try{
            String SQL = """
                    select 
                        transit_id as transitId,
                    	transit_name_kz as transitNameKz,transit_name_ru as transitNameRu,transit_name_en as transitNameEn,
                    	transit_value as transitValue,title_id as titleId,year_id as yearId,measure_id as measureId
                    from carnet_transit where transit_id = ?
                """;
            Transit r = this.template.queryForObject(SQL,new BeanPropertyRowMapper<>(Transit.class),new Object[]{id});
            return r;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }

    }
}
