package com.banqtech.model.carnet.statistic.transit;

import lombok.Data;

import java.io.Serializable;
@Data
public class TransitFilter {
    private String filter;

    private long titleId ;
    private long yearId;
    private long measureId;

    private int currentPage ;
    private int perPage;
}
