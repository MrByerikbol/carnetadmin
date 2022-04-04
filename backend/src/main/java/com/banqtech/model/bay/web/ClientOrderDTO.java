package com.banqtech.model.bay.web;

import lombok.Data;

import java.io.Serializable;
@Data
public class ClientOrderDTO implements Serializable {
    private long catId;
    private String catName;
    private long catCode;

    private long measureId;
    private String measureName;
    private long measureCode;

    private long colorId;
    private String colorName;
    private long colorCode;

    private int productCount;
    private long infoId;
    private String userName ;
    private String secureKey;
    private double productPrice;
}
