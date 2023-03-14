package com.banqtech.model.carnet.hall;

import com.banqtech.model.ClientList;

public interface HallCore {
    public boolean add(Hall hall);
    public boolean update(Hall hall);
    public boolean delete(long id);
    public ClientList list(HallFilter filter);
    public Hall current(long id);
}
