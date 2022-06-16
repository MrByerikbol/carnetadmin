package com.banqtech.model.carnet.statistic.port;
import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.warehouse.WareHouseCoreSQL;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
public class PortCoreSQL implements PortCore{
    private JdbcTemplate template;
    public PortCoreSQL(JdbcTemplate template){
        this.template = template;
    }
    @Override
    public boolean add(Port p) {
        try{
            String SQL = """
                    insert into carnet_port (
                    	product_value,year_id,month_id,title_id,measure_id,is_add,inout_id,cat_id 
                    ) values(?,?,?,?,?,?,?,?)
                """;
            String inoutId = p.getInoutId()==0 ? null : String.valueOf(p.getInoutId());
            template.update(SQL,new Object[]{
                    p.getProductValue(),p.getYearId(),p.getMonthId(),p.getTitleId(),p.getMeasureId(),p.getIsAdd(),inoutId,p.getCatId()
            });
            return true;
        }catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Port p) {
        String SQL = """
                    update carnet_port set 
                    	product_value = ? ,year_id = ?,month_id = ?,title_id = ?,measure_id = ?,is_add = ?,inout_id = ?,cat_id = ?
                    where port_id = ?
                """;
        String inoutId = p.getInoutId()==0 ? null : String.valueOf(p.getInoutId());
        template.update(SQL,new Object[]{
                p.getProductValue(),p.getYearId(),p.getMonthId(),p.getTitleId(),p.getMeasureId(),p.getIsAdd(),inoutId,p.getCatId(),p.getPortId()
        });
        return true;
    }

    @Override
    public boolean delete(long id) {
        try{
            String SQL = """
                        delete from carnet_port where port_id = ?
                    """;
            this.template.update(SQL,new Object[]{id});
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public ClientList list(PortFilter filter){
        try{
            String SQL = """
                        select\s
                         cp.port_id as portId,
                         cp.product_value as productValue ,
                         cp.is_add as isAdd ,
                         ry.year_val as yearValue,
                         rm.month_val as monthValue,
                         st.title_name_kz as titleNameKz,
                         st.title_name_ru as titleNameRu,
                         st.title_name_en as titleNameEn,
                         cm.measure_name_ru as measureName ,\s
                         io.name_ru  as inoutName,
                         pc.cat_name_ru as catName\s
                         from carnet_port cp\s
                        	 left join carnet_rep_year ry on cp.year_id = ry.year_id\s
                        	 left join carnet_rep_month rm on cp.month_id = rm.month_id\s
                        	 left join carnet_statistic_title st on cp.title_id = st.title_id\s
                        	 left join carnet_transit_measure cm on cp.measure_id = cm.measure_id\s
                        	 left join carnet_statistic_inout io on cp.inout_id = io.id\s
                        	 left join carnet_product_cat pc on cp.cat_id = pc.cat_id
                    """;
            String defaultFilter = null;
            Object[] defaultP = null;
            return doFilter(filter,defaultFilter,defaultP,SQL);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public ClientList doFilter(PortFilter rfilter, String defaultFilter, Object[] defaultP , String mainSQL) {
        Object[] t = defaultP==null ? new Object[]{} : defaultP;
        long titleId = rfilter.getTitleId();
        if(titleId>0){
            if(defaultFilter!=null){
                defaultFilter = """
                          and cp.title_id = ? 
                        """;
            }else{
                defaultFilter = """
                          where cp.title_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{titleId});
        }
        long yearId = rfilter.getYearId();
        if(yearId>0){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and cp.year_id = ? 
                        """;
            }else{
                defaultFilter = """
                        where cp.year_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{yearId});
        }
        long measureId = rfilter.getMeasureId();
        if(measureId>0){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and cp.measure_id = ? 
                        """;
            }else{
                defaultFilter = """
                        where cp.measure_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{measureId});
        }
        long catId = rfilter.getCatId();
        if(catId > 0){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and cp.cat_id = ? 
                        """;
            }else{
                defaultFilter = """
                        where cp.cat_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{catId});
        }
        long inOutId = rfilter.getInoutId();
        if(inOutId > 0){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and cp.inout_id = ? 
                        """;
            }else{
                defaultFilter = """
                        where cp.inout_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{inOutId});
        }
        String mainFilter = "%"+rfilter.getFilter()+"%";
        if(!rfilter.getFilter().isBlank()){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and ( 
                            upper(pc.cat_name_kz) like upper(%s) or upper(pc.cat_name_ru) like upper(%s) or upper(pc.cat_name_en) like upper(%s)
                        ) 
                """;
            }else{
                defaultFilter = """
                        where  
                           upper(pc.cat_name_kz) like upper(%s) or upper(pc.cat_name_ru) like upper(%s) or upper(pc.cat_name_en) like upper(%s)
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
        mainSQL = mainSQL + " group by cp.port_id order by cp.year_id desc limit ? , ? ";

        t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{(rfilter.getCurrentPage()-1)* rfilter.getPerPage(),rfilter.getPerPage()});
        List list = template.query(mainSQL,new BeanPropertyRowMapper(Port.class),t);
        return new ClientList(list,recordCount);
    }
    @Override
    public Port current(long id) {
        try{
            String SQL = """
                    select 
                        cp.port_id as portId,
                        cp.product_value as productValue,
                        cp.year_id as yearId,
                        cp.month_id as monthId,
                        cp.title_id as titleId,
                        cp.measure_id as measureId,
                        IFNULL(cp.inout_id,0) as inoutId,
                        cp.cat_id as catId
                        
                    from carnet_port cp where port_id = ?
                """;
            Port r = this.template.queryForObject(SQL,new BeanPropertyRowMapper<>(Port.class),new Object[]{id});
            return r;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
