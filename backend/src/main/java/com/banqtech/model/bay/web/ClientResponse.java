package com.banqtech.model.bay.web;

import lombok.Data;

import java.util.List;

@Data
public class ClientResponse {
    private List<ClientOrderDTO> calcedPrices;
    private double totalPrice ;
}
