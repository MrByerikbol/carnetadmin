package com.banqtech.model.carnet.warehouse;

import com.banqtech.model.ClientList;

import java.util.List;

public interface WareHouseCore {
    public boolean addWareHouse(WareHouse wareHouse);
    public boolean updateWareHouse(WareHouse wareHouse);
    public boolean deleteWareHouse(long Id);
    public ClientList wareHouseList(WareHouseFilter filter);
    public WareHouse current(long wareHouseId);
}
