package com.banqtech.model.carnet.statistic.port;
import lombok.Data;
import java.io.Serializable;

@Data
public class Port implements Serializable {
    private long portId;
    private double productValue;
    private long yearId;
    private long monthId;
    private long titleId;
    private long measureId;
    private long  inoutId;
    private long catId;
    private int isAdd;

    private String yearValue;
    private String monthValue;
    private String titleNameKz;
    private String titleNameRu;
    private String titleNameEn;
    private String measureName;
    private String inoutName;
    private String catName;
}
