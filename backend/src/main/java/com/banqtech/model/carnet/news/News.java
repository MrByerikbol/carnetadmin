package com.banqtech.model.carnet.news;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
@Data
public class News implements Serializable {
    private long newsId ;
    private String newsNameKz;
    private String newsNameRu;
    private String newsNameEn;
    private String newsDescKz;
    private String newsDescRu;
    private String newsDescEn;
    private String newsMoreKz;
    private String newsMoreRu;
    private String newsMoreEn;
    private String imagePath;
    private int viewCount;
    private int commentCount;
    private int likeCount;
    @JsonIgnore
    private Object[] fileList = {};
}
