package com.banqtech.model.carnet.statistic.transit;

import lombok.Data;

import java.io.Serializable;
@Data
public class Transit implements Serializable {
    private long transitId;
    private String transitNameKz;
    private String transitNameRu;
    private String transitNameEn;
    private double transitValue;
    private long titleId;
    private long yearId;
    private long yearValue;
    private long measureId;
    private String measureName;
}
