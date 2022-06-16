package com.banqtech.model.carnet.statistic.port;

import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.statistic.transit.Transit;
import com.banqtech.model.carnet.statistic.transit.TransitFilter;

public interface PortCore {
    public boolean add(Port p);
    public boolean update(Port t);
    public boolean delete(long Id);
    public ClientList list(PortFilter filter);
    public Port current(long id);
}
