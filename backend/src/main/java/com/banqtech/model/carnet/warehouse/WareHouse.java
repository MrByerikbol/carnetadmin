package com.banqtech.model.carnet.warehouse;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class WareHouse implements Serializable {
    private long wareHouseId ;
    private String wareHouseNameKz;
    private String wareHouseNameRu;
    private String wareHouseNameEn;
    private long classId;
    private long catId;
    private String addressKz;
    private String addressRu;
    private String addressEn;
    private String workTime;
    private String lat;
    private String lan;
    private double wareHouseSize;
    private String phoneNumber;
    private String countryNameKz;
    private String countryNameRu;
    private String countryNameEn;
    private String cityNameKz;
    private String cityNameRu;
    private String cityNameEn;
    private String catNameKz;
    private String catNameRu;
    private String catNameEn;
    private List<Long> services;
}
