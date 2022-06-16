package com.banqtech.model.carnet.statistic.port;

import lombok.Data;

import java.io.Serializable;

@Data
public class PortFilter implements Serializable {
    private String filter;

    private long titleId ;
    private long yearId;
    private long measureId;
    private long catId;
    private int isAdd;
    private long inoutId;
    private int currentPage ;
    private int perPage;
}
