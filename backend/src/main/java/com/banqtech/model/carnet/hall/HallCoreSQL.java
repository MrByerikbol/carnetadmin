package com.banqtech.model.carnet.hall;
import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.statistic.port.Port;
import com.banqtech.model.carnet.statistic.port.PortFilter;
import com.banqtech.model.carnet.warehouse.WareHouseCoreSQL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

public class HallCoreSQL implements HallCore{
    JdbcTemplate template;
    public HallCoreSQL(JdbcTemplate template){
        this.template = template;
    }
    @Override
    public boolean add(Hall hall) {
        try{
            String rootSQL = """
                    insert into carnet_hall_root(
                        from_point_name_kz ,
                        from_point_name_ru ,
                        from_point_name_en ,
                        end_point_name_kz ,
                        end_point_name_ru ,
                        end_point_name_en     
                    )
                    values (
                        ?,?,?,?,?,?
                    )
                """;
            KeyHolder keyHolder = new GeneratedKeyHolder();
            template.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(rootSQL, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, hall.getFromCountry().getNameRu());
                ps.setString(2, hall.getFromCountry().getNameRu());
                ps.setString(3, hall.getFromCountry().getNameRu());
                ps.setString(4, hall.getToCountry().getNameRu());
                ps.setString(5, hall.getToCountry().getNameRu());
                ps.setString(6, hall.getToCountry().getNameRu());
                return ps;
            }, keyHolder);
            long rootId = keyHolder.getKey().longValue();
            String citySQL = """
                        insert into carnet_international_hall(
                            root_id , 
                            order_index , 
                            from_address,
                            from_lat, 
                            from_lan,
                            to_address,
                            to_lat,
                            to_lan
                        ) values (?,?,?,?,?,?,?,?)
                    """;
            String waySQL = """
                        insert into carnet_hall_way_points
                        (
                            hall_id , 
                            lat,
                            lng
                        ) values(?,?,?)
                    """;
            String maxOrderIndexSQL = "select max(order_index) from carnet_international_hall";


            for(HallCity city : hall.getCities()){
                KeyHolder cityKey = new GeneratedKeyHolder();

                template.update(connection -> {
                    PreparedStatement ps = connection.prepareStatement(citySQL, Statement.RETURN_GENERATED_KEYS);
                    ps.setLong(1, rootId);
                    ps.setInt(2, city.getOrderIndex());
                    ps.setString(3, city.getFromAddress());
                    ps.setDouble(4, city.getFromLat());
                    ps.setDouble(5, city.getFromLan());
                    ps.setString(6, city.getToAddress());
                    ps.setDouble(7, city.getToLat());
                    ps.setDouble(8, city.getToLan());
                    return ps;
                }, cityKey);
                long hallId = cityKey.getKey().longValue();
                for (HallWayPoint p : city.getWayPoints()){
                    this.template.update(waySQL,new Object[]{hallId,p.getLat(),p.getLng()});
                }

            }
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Hall hall) {
        return false;
    }

    @Override
    public boolean delete(long id) {
        try{
            String delSQL = """
                    delete from carnet_hall_root where hall_root_id = ?
                    """;
            this.template.update(delSQL,new Object[]{id});
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ClientList list(HallFilter filter) {
        try{
            String SQL = """
                    select 
                        r.hall_root_id as rootId ,
                        r.from_point_name_ru as fromPointName,
                        r.end_point_name_ru as endPointName ,
                        h.from_address as fromAddress, 
                        h.to_address as toAddress 
                    from 
                    carnet_hall_root r 
                    left join carnet_international_hall h on r.hall_root_id = h.root_id
                    """;
            String defaultFilter = null;
            Object[] defaultP = null;
            return doFilter(filter,defaultFilter,defaultP,SQL);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    public ClientList doFilter(HallFilter rfilter, String defaultFilter, Object[] defaultP , String mainSQL) {
        Object[] t = defaultP==null ? new Object[]{} : defaultP;
        long rootId = rfilter.getRootId();
        if(rootId>0){
            if(defaultFilter!=null){
                defaultFilter = """
                          and h.root_id = ? 
                        """;
            }else{
                defaultFilter = """
                          where h.root_id = ? 
                        """;
            }
            t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{rootId});
        }
        String mainFilter = "%"+rfilter.getFilter()+"%";

        if(!rfilter.getFilter().isBlank()){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and ( 
                            upper(r.from_point_name_kz) like upper(%s) or upper(r.from_point_name_ru) like upper(%s) or upper(r.from_point_name_en) like upper(%s)
                        ) 
                """;
            }else{
                defaultFilter = """
                        where  
                           upper(r.from_point_name_kz) like upper(%s) or upper(r.from_point_name_ru) like upper(%s) or upper(r.from_point_name_en) like upper(%s)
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

        mainSQL = mainSQL + " group by h.hall_id  limit ? , ? ";

        t = WareHouseCoreSQL.concatWithArrayCopy(t,new Object[]{(rfilter.getCurrentPage()-1)* rfilter.getPerPage(),rfilter.getPerPage()});
        List list = template.query(mainSQL,new BeanPropertyRowMapper(Hall.class),t);
        return new ClientList(list,recordCount);
    }

    @Override
    public Hall current(long id) {
        return null;
    }
}
