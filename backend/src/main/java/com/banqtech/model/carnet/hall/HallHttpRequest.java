package com.banqtech.model.carnet.hall;

import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.statistic.port.PortCore;
import com.banqtech.model.carnet.statistic.port.PortCoreSQL;
import com.banqtech.model.carnet.statistic.port.PortFilter;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/carnet/hall")
public class HallHttpRequest {
    @Autowired
    JdbcTemplate template;
    @PostMapping
    public String addHall(@RequestBody Hall hall){
        return addHallImpl(new HallCoreSQL(template),hall) ? "success" : "error";
    }
    public boolean addHallImpl(HallCore core , Hall hall){
        return core.add(hall);
    }
    @PostMapping("/list")
    public ClientList hallListRequest(@RequestBody HallFilter filter){
        return hallListImpl(filter,new HallCoreSQL(template));
    }
    @DeleteMapping("/{id}")
    public String deleteHall(@PathVariable long id){
        return deleteHallImpl(new HallCoreSQL(template),id) ? "success" : "error";
    }
    public boolean deleteHallImpl(HallCore core,long id){
        return core.delete(id);
    }
    public ClientList hallListImpl(HallFilter filter, HallCore core){
        return core.list(filter);
    }
    @GetMapping("/roothalls")
    public List getRootHalls(){
        String rootSQL  = """
                select 
                hall_root_id as hallRootId,
                from_point_name_ru as fromPointName ,
                end_point_name_ru as endPointName 
                from carnet_hall_root  
                group by concat_ws("-",from_point_name_ru,end_point_name_ru)
                """;
        return template.queryForList(rootSQL);
    }
}
