package com.banqtech.model.carnet.warehouse;

import lombok.Data;

@Data
public class WareHouseFilter {
    private String filter;
    private long classId ;
    private long catId;

    private int beginIndex ;
    private int itemsPerPage;
}
