package com.banqtech.model.carnet.hall;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class Hall implements Serializable {
    private long rootId ;
    private long hallId ;

    private HallCountry fromCountry;
    private HallCountry toCountry;

    private List<HallCity> cities;

    //for the list
    private String fromPointName;
    private String endPointName ;

    private String fromAddress;
    private String toAddress;

}
