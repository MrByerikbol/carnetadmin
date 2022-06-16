package com.banqtech.model.carnet.warehouse;

import com.banqtech.model.ClientList;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;


import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Arrays;
import java.util.List;

public class WareHouseCoreSQL implements WareHouseCore{
    private final JdbcTemplate template;

    public WareHouseCoreSQL(JdbcTemplate template){
        this.template = template;
    }
    public boolean deleteWareHouse(long wareHouseId){
        try{
            String SQL = """
                    delete from carnet_warehouse where warehouse_id = ?
                    """;
            this.template.update(SQL,new Object[]{wareHouseId});
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
    public WareHouse current(long wareHouseId){
        try {
            String SQL = """
                    select
                        w.warehouse_id as wareHouseId,
                        w.warehouse_name_kz as wareHouseNameKz,
                        w.warehouse_name_ru as wareHouseNameRu,
                        w.warehouse_name_en as wareHouseNameEn,
                        w.class_id as classId,
                        w.cat_id as catId,
                        w.address_kz as addressKz,
                        w.address_en as addressEn,
                        w.address_ru as addressRu,
                        w.work_time as workTime,
                        w.lat as lat,w.lan as lan,
                        w.warehouse_size as wareHouseSize,
                        w.phone_number as phoneNumber,
                        w.country_name_kz as countryNameKz,
                        w.country_name_ru as countryNameRu,
                        w.country_name_en as countryNameEn,
                        w.city_name_kz as cityNameKz,
                        w.city_name_ru as cityNameRu,
                        w.city_name_en as cityNameEn,
                        c.cat_name_kz as catNameKz,
                        c.cat_name_kz as catNameRu,
                        c.cat_name_kz as catNameEn
                    from carnet_warehouse w 
                    left join carnet_class cl on w.class_id = cl.class_id
                    left join carnet_warehouse_cat c on w.cat_id = c.cat_id
                    where w.warehouse_id = ? 
                """;
            String serviceSQL = """
                        select service_id as serviceId from carnet_warehouse_service_rel where warehouse_id = ?  
                    """;
            List<Long> services = template.queryForList(serviceSQL,Long.class,new Object[]{wareHouseId});
            WareHouse wareHouse = template.queryForObject(SQL,new BeanPropertyRowMapper<>(WareHouse.class),new Object[]{wareHouseId});
            wareHouse.setServices(services);

            return wareHouse;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    @Override
    public boolean addWareHouse(WareHouse w) {
        try {
            String SQL = """
                    insert into carnet_warehouse (
                        warehouse_name_kz,
                        warehouse_name_ru,
                        warehouse_name_en,
                       	class_id ,
                       	cat_id,
                       	address_kz,
                       	address_en,
                       	address_ru,
                       	work_time,
                        lat,
                        lan,
                        warehouse_size,
                        phone_number,
                        country_name_kz,
                        country_name_ru,
                        country_name_en,
                        city_name_kz,
                        city_name_ru,
                        city_name_en
                    ) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
                """;
            KeyHolder keyHolder = new GeneratedKeyHolder();
            template.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, w.getWareHouseNameKz());
                ps.setString(2, w.getWareHouseNameRu());
                ps.setString(3, w.getWareHouseNameEn());
                ps.setLong(4, w.getClassId());
                ps.setLong(5, w.getCatId());
                ps.setString(6, w.getAddressKz());
                ps.setString(7, w.getAddressRu());
                ps.setString(8, w.getAddressEn());
                ps.setString(9, w.getWorkTime());
                ps.setString(10, w.getLat());
                ps.setString(11, w.getLan());
                ps.setDouble(12, w.getWareHouseSize());
                ps.setString(13, w.getPhoneNumber());
                ps.setString(14, w.getCountryNameKz());
                ps.setString(15,w.getCountryNameRu());
                ps.setString(16,w.getCountryNameEn());
                ps.setString(17,w.getCityNameKz());
                ps.setString(18,w.getCityNameRu());
                ps.setString(19,w.getCityNameEn());
                return ps;
            }, keyHolder);
            if(w.getServices().size()>0){
                long newId = keyHolder.getKey().longValue();
                String serviceSQL = """
                    insert into carnet_warehouse_service_rel (warehouse_id,service_id) values(?,?)
                    """;
                w.getServices().stream().forEach(s->{
                    this.template.update(serviceSQL,new Object[]{newId,s});
                });
            }
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public boolean updateWareHouse(WareHouse w) {
        try {
            String SQL = """
                    update carnet_warehouse 
                        set
                        warehouse_name_kz = ?,
                        warehouse_name_ru = ?,
                        warehouse_name_en = ?,
                       	class_id = ?,
                       	cat_id = ?,
                       	address_kz = ?,
                       	address_en = ?,
                       	address_ru = ?,
                       	work_time = ?,
                        lat = ?,
                        lan = ?,
                        warehouse_size = ?,
                        phone_number = ?,
                        country_name_kz = ?,
                        country_name_ru = ?,
                        country_name_en = ?,
                        city_name_kz = ?,
                        city_name_ru = ?,
                        city_name_en = ?
                        where warehouse_id = ?
                """;
            KeyHolder keyHolder = new GeneratedKeyHolder();
            template.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(SQL, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, w.getWareHouseNameKz());
                ps.setString(2, w.getWareHouseNameRu());
                ps.setString(3, w.getWareHouseNameEn());
                ps.setLong(4, w.getClassId());
                ps.setLong(5, w.getCatId());
                ps.setString(6, w.getAddressKz());
                ps.setString(7, w.getAddressRu());
                ps.setString(8, w.getAddressEn());
                ps.setString(9, w.getWorkTime());
                ps.setString(10, w.getLat());
                ps.setString(11, w.getLan());
                ps.setDouble(12, w.getWareHouseSize());
                ps.setString(13, w.getPhoneNumber());
                ps.setString(14, w.getCountryNameKz());
                ps.setString(15,w.getCountryNameRu());
                ps.setString(16,w.getCountryNameEn());
                ps.setString(17,w.getCityNameKz());
                ps.setString(18,w.getCityNameRu());
                ps.setString(19,w.getCityNameEn());

                ps.setLong(20,w.getWareHouseId());
                return ps;
            }, keyHolder);
            if(w.getServices().size()>0){
                long newId = w.getWareHouseId();
                template.update("delete from carnet_warehouse_service_rel where warehouse_id = ?",new Object[]{newId});

                String serviceSQL = """
                    insert into carnet_warehouse_service_rel (warehouse_id,service_id) values(?,?)
                    """;
                w.getServices().stream().forEach(s->{
                    this.template.update(serviceSQL,new Object[]{newId,s});
                });
            }
            return true;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public ClientList wareHouseList(WareHouseFilter filter){
        try{
            String SQL = """
                    select
                        w.warehouse_id as wareHouseId,
                        w.warehouse_name_kz as wareHouseNameKz,
                        w.warehouse_name_ru as wareHouseNameRu,
                        w.warehouse_name_en as wareHouseNameEn,
                        w.class_id as classId,
                        w.cat_id as catId,
                        w.address_kz as addressKz,
                        w.address_en as addressEn,
                        w.address_ru as addressRu,
                        w.work_time as workTime,
                        w.lat as lat,w.lan as lan,
                        w.warehouse_size as wareHouseSize,
                        w.phone_number as phoneNumber,
                        w.country_name_kz as countryNameKz,
                        w.country_name_ru as countryNameRu,
                        w.country_name_en as countryNameEn,
                        w.city_name_kz as cityNameKz,
                        w.city_name_ru as cityNameRu,
                        w.city_name_en as cityNameEn,
                        c.cat_name_kz as catNameKz,
                        c.cat_name_kz as catNameRu,
                        c.cat_name_kz as catNameEn
                    from carnet_warehouse w 
                    left join carnet_class cl on w.class_id = cl.class_id
                    left join carnet_warehouse_cat c on w.cat_id = c.cat_id 
                """;
            String defaultFilter = null;
            Object[] defaultP = null;
            return doFilter(filter,defaultFilter,defaultP,SQL);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
    public static <T> T[] concatWithArrayCopy(T[] array1, T[] array2) {
        T[] result = Arrays.copyOf(array1, array1.length + array2.length);
        System.arraycopy(array2, 0, result, array1.length, array2.length);
        return result;
    }
    public ClientList doFilter(WareHouseFilter rfilter,String defaultFilter,Object[] defaultP ,String mainSQL) {
        Object[] t = defaultP==null ? new Object[]{} : defaultP;
        long classId = rfilter.getClassId();
        if(classId>0){
            if(defaultFilter!=null){
                defaultFilter = """
                          and w.class_id = ? 
                        """;
            }else{
                defaultFilter = """
                          where w.class_id = ? 
                        """;
            }
            t = concatWithArrayCopy(t,new Object[]{classId});
        }
        long catId = rfilter.getCatId();
        if(catId>0){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and w.cat_id = ? 
                        """;
            }else{
                defaultFilter = """
                        where w.cat_id = ? 
                        """;
            }
            t = concatWithArrayCopy(t,new Object[]{catId});
        }
        String mainFilter = "%"+rfilter.getFilter()+"%";
        if(!rfilter.getFilter().isBlank()){
            if(defaultFilter!=null){
                defaultFilter = defaultFilter + """
                        and ( 
                            upper(warehouse_name_kz) like upper(%s) or upper(warehouse_name_ru) like upper(%s) or upper(warehouse_name_en) like upper(%s)
                            or upper(country_name_kz) like upper(%s) or upper(country_name_ru) like upper(%s) or upper(country_name_en) like upper(%s)
                            or upper(city_name_kz) like upper(%s) or upper(city_name_ru) like upper(%s) or upper(city_name_en) like upper(%s)
                            or upper(address_kz) like upper(%s) or upper(address_ru) like upper(%s) or upper(address_en) like upper(%s) or upper(w.warehouse_size) like upper(%s) 
                        ) 
                """;
            }else{
                defaultFilter = """
                        where  
                            upper(warehouse_name_kz) like upper(%s) or upper(warehouse_name_ru) like upper(%s) or upper(warehouse_name_en) like upper(%s)
                            or upper(country_name_kz) like upper(%s) or upper(country_name_ru) like upper(%s) or upper(country_name_en) like upper(%s)
                            or upper(city_name_kz) like upper(%s) or upper(city_name_ru) like upper(%s) or upper(city_name_en) like upper(%s)
                            or upper(address_kz) like upper(%s) or upper(address_ru) like upper(%s) or upper(address_en) like upper(%s) or upper(w.warehouse_size) like upper(%s)
                """;
            }
            defaultFilter=String.format(defaultFilter,"?","?","?","?","?","?","?","?","?","?","?","?","?");
            t = concatWithArrayCopy(t,new Object[]{mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,mainFilter,});
        }
        mainSQL = defaultFilter !=null ? mainSQL + defaultFilter : mainSQL;
        String countSQL = """
                    select count(*) from (%s) t 
                """;
        long recordCount = template.queryForObject(String.format(countSQL,mainSQL),Long.class,t);
        mainSQL = mainSQL + " group by w.warehouse_id order by w.warehouse_id desc limit ? , ? ";
        t = concatWithArrayCopy(t,new Object[]{(rfilter.getBeginIndex()-1)* rfilter.getItemsPerPage(),rfilter.getItemsPerPage()});
        List list = template.query(mainSQL,new BeanPropertyRowMapper(WareHouse.class),t);
        return new ClientList(list,recordCount);
    }
}
