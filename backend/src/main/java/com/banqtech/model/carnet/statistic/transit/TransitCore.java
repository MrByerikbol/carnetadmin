package com.banqtech.model.carnet.statistic.transit;

import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.warehouse.WareHouse;
import com.banqtech.model.carnet.warehouse.WareHouseFilter;

public interface TransitCore {
    public boolean add(Transit t);
    public boolean update(Transit t);
    public boolean delete(long Id);
    public ClientList list(TransitFilter filter);
    public Transit current(long id);
}
