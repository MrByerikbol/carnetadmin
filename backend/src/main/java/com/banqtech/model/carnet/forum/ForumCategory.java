package com.banqtech.model.carnet.forum;

import lombok.Data;
import java.io.Serializable;
@Data
public class ForumCategory implements Serializable {
    private long catId;
    private String catNameKz;
    private String catNameRu;
    private String catNameEn;
    private long titleId;
    private int titleCount;
}
