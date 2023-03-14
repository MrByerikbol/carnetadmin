package com.banqtech.model.carnet.statistic.port;

import com.banqtech.model.ClientList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/carnet/port")
public class PortHttpRequest {
    @Autowired
    JdbcTemplate template;
    @GetMapping("/{id}")
    public Port currentPort(@PathVariable long id){
        return currentPortImpl(new PortCoreSQL(template),id);
    }
    public Port currentPortImpl(PortCore core, long id){
        return core.current(id);
    }
    @PostMapping("/list")
    public ClientList transitListRequest(@RequestBody PortFilter filter){
        return portListImpl(filter,new PortCoreSQL(template));
    }
    public ClientList portListImpl(PortFilter filter, PortCore core){
        return core.list(filter);
    }
    @PostMapping
    public String addTransit(@RequestBody Port t){
        return addPortImpl(t,new PortCoreSQL(template)) ? "success" : "error";
    }
    public boolean addPortImpl(Port t , PortCore core ){
        return core.add(t);
    }
    @PutMapping
    public String updateTransit(@RequestBody Port t){
        return updatePortImpl(t,new PortCoreSQL(template)) ? "success" : "error";
    }
    public boolean updatePortImpl(Port t , PortCore core ){
        return core.update(t);
    }
    @DeleteMapping("/{id}")
    public String deleteWareHouse(@PathVariable long id){
        return deletePortImpl(id,new PortCoreSQL(template)) ? "success" : "error";
    }
    public boolean deletePortImpl(long id,PortCore core){
        return core.delete(id);
    }
    @GetMapping("/portref")
    public Map<String,Object> transitRefRequest(){

        String titleSQL = """
                   select title_id as titleId, title_name_kz as titleNameKz,
                   title_name_ru as titleNameRu,title_name_en as titleNameEn from carnet_statistic_title
                   where statistic_type = 2    
                """;
        String yearSQL = """
                    select year_id as yearId , year_val as yearValue 
                    from carnet_rep_year  
                """;
        String monthSQL = """
                    select month_id as monthId , month_val as monthValue 
                    from carnet_rep_month  
                """;
        String measureSQL = """
                    select 
                    measure_id as measureId,
                    measure_name_ru as measureName
                    
                    from carnet_transit_measure 
                """;
        String productCatSQL = """
                    SELECT\s
                        cat_id as catId ,
                        cat_name_kz as catNameKz,
                        cat_name_ru as catNameRu ,\s
                        cat_name_en as catNameEn\s
                    from carnet_product_cat cpc\s
                """;
        String inoutSQL  = """
                    SELECT
                    id as id ,\s
                    name_kz as nameKz ,
                    name_ru as nameRu\s
                    from carnet_statistic_inout csi\s
                """;
        Map<String,Object> result = new HashMap<String,Object>();
        result.put("titles",template.queryForList(titleSQL));
        result.put("years",template.queryForList(yearSQL));
        result.put("months",template.queryForList(monthSQL));
        result.put("measures",template.queryForList(measureSQL));
        result.put("productcats",template.queryForList(productCatSQL));
        result.put("inouts",template.queryForList(inoutSQL));
        //serik nachin hartsaga (daraan zaah bolson ter jilee shuud)  bolov saihan
        //daa 2022-07-12 @Enu main office
        return result;
    }
}

