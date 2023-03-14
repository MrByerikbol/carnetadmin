package com.banqtech.model.carnet.hall;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class HallCity implements Serializable {
    private String fromAddress ;
    private double fromLat;
    private double fromLan;
    private String toAddress;
    private double toLat;
    private double toLan;
    private int orderIndex;
    private long rootId ;
    private List<HallWayPoint> wayPoints ;

    private String fromPointName ;
    private String endPointName;
}
