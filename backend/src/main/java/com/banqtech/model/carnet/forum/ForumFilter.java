package com.banqtech.model.carnet.forum;

import lombok.Data;

@Data
public class ForumFilter {
    private String filter;
    private int currentPage ;
    private int perPage;
}
