package com.banqtech.model.carnet.statistic.transit;
import com.banqtech.model.ClientList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/carnet/transit")
public class TransitHttpRequest {
    @Autowired
    JdbcTemplate template;
    @GetMapping("/{id}")
    public Transit currentWareHouse(@PathVariable long id){
        return currentTransitImpl(new TransitCoreSQL(template),id);
    }
    public Transit currentTransitImpl(TransitCore core, long id){
        return core.current(id);
    }
    @PostMapping("/list")
    public ClientList transitListRequest(@RequestBody TransitFilter filter){
        return transitListImpl(filter,new TransitCoreSQL(template));
    }
    public ClientList transitListImpl(TransitFilter filter, TransitCore core){
        return core.list(filter);
    }
    @PostMapping
    public String addTransit(@RequestBody Transit t){
        return addTransitImpl(t,new TransitCoreSQL(template)) ? "success" : "error";
    }
    public boolean addTransitImpl(Transit t , TransitCore core ){
        return core.add(t);
    }
    @PutMapping
    public String updateTransit(@RequestBody Transit t){
        return updateWareTransiteImpl(t,new TransitCoreSQL(template)) ? "success" : "error";
    }
    public boolean updateWareTransiteImpl(Transit t , TransitCore core ){
        return core.update(t);
    }
    @DeleteMapping("/{id}")
    public String deleteWareHouse(@PathVariable long id){
        return deleteTransitImpl(id,new TransitCoreSQL(template)) ? "success" : "error";
    }
    public boolean deleteTransitImpl(long id,TransitCore core){
        return core.delete(id);
    }

    @GetMapping("/transitref")
    public Map<String,Object> transitRefRequest(){

        String titleSQL = """
                   select title_id as titleId, title_name_kz as titleNameKz,
                   title_name_ru as titleNameRu,title_name_en as titleNameEn from carnet_statistic_title    
                """;
        String yearSQL = """
                    select year_id as yearId , year_val as yearValue 
                    from carnet_rep_year  
                """;
        String measureSQL = """
                    select 
                    measure_id as measureId,
                    measure_name_ru as measureName
                    
                    from carnet_transit_measure 
                """;

        Map<String,Object> result = new HashMap<String,Object>();
        result.put("titles",template.queryForList(titleSQL));
        result.put("years",template.queryForList(yearSQL));
        result.put("measures",template.queryForList(measureSQL));

        return result;
    }
}
