package com.banqtech.model.carnet.hall;

import lombok.Data;

import java.io.Serializable;
@Data
public class HallWayPoint implements Serializable {
    private long wayId ;
    private double lat;
    private double lng ;
    private long hallId ;


}
