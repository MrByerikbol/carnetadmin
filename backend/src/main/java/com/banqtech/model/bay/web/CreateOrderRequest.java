package com.banqtech.model.bay.web;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequest {
    private String userName ;
    private String secureKey;
    private List<ClientOrderDTO> orderDetails;
    private long infoId;
}
