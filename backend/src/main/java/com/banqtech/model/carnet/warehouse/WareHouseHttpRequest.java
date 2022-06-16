package com.banqtech.model.carnet.warehouse;
import com.banqtech.model.ClientList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/carnet/warehouse")
public class WareHouseHttpRequest {
    @Autowired
    JdbcTemplate template;
    @GetMapping("/{wareHouseId}")
    public WareHouse currentWareHouse(@PathVariable long wareHouseId){
        return currentWareHouseImpl(new WareHouseCoreSQL(template),wareHouseId);
    }
    public WareHouse currentWareHouseImpl(WareHouseCore core,long wareHouseid){
        return core.current(wareHouseid);
    }
    @PostMapping("/list")
    public ClientList wareHouseListReq(@RequestBody WareHouseFilter filter){
        return wareHouseListImpl(filter,new WareHouseCoreSQL(template));
    }
    public ClientList wareHouseListImpl(WareHouseFilter filter, WareHouseCore core){
        return core.wareHouseList(filter);
    }
    @PostMapping
    public String addWareHouse(@RequestBody WareHouse w){
        return addWareHouseImpl(w,new WareHouseCoreSQL(template)) ? "success" : "error";
    }
    public boolean addWareHouseImpl(WareHouse wareHouse , WareHouseCore core ){
        return core.addWareHouse(wareHouse);
    }
    @PutMapping
    public String updateWareHouse(@RequestBody WareHouse w){
        return updateWareHouseImpl(w,new WareHouseCoreSQL(template)) ? "success" : "error";
    }
    public boolean updateWareHouseImpl(WareHouse wareHouse , WareHouseCore core ){
        return core.updateWareHouse(wareHouse);
    }
    @DeleteMapping("/{wareHouseId}")
    public String deleteWareHouse(@PathVariable long wareHouseId){
        return deleteWareHouseImpl(wareHouseId,new WareHouseCoreSQL(template)) ? "success" : "error";
    }
    public boolean deleteWareHouseImpl(long wareHouseId,WareHouseCore core){
        return core.deleteWareHouse(wareHouseId);
    }
    @GetMapping("/cats")
    public Map<String,Object> wareHouseCatRequest(){
        String catSQL = """
                    select cat_id as catId , cat_name_kz as catNameKz , cat_name_ru as catNameRu, cat_name_en as catNameEn
                    from carnet_warehouse_cat   
                """;
        String classSQL = """
                    select class_id as classId , class_name as className 
                    from carnet_class  
                """;
        String serviceSQL = """
                    select 
                    service_id as serviceId , 
                    service_name_kz as serviceNameKz,
                    service_name_ru as serviceNameRu,
                    service_name_en as serviceNameEn
                    from carnet_service 
                """;
        Map<String,Object> result = new HashMap<String,Object>();
        result.put("cats",template.queryForList(catSQL));
        result.put("classes",template.queryForList(classSQL));
        result.put("services",template.queryForList(serviceSQL));
        return result;
    }
}
