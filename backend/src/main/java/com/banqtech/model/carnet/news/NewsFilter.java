package com.banqtech.model.carnet.news;

import lombok.Data;

@Data
public class NewsFilter {
    String filter;
    private int currentPage ;
    private int perPage;
}
