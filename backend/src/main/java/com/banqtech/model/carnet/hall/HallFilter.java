package com.banqtech.model.carnet.hall;

import lombok.Data;

@Data
public class HallFilter {
    private String filter;
    private long rootId;
    private int currentPage ;
    private int perPage;
}
