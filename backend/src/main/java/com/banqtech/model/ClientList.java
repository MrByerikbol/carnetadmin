package com.banqtech.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
public class ClientList  implements  Serializable{
    private List items;
    private long recordCount;
}
