package com.banqtech.model.carnet.news;

import com.banqtech.model.ClientList;
import org.springframework.core.io.Resource;

public interface NewsCore {
    public boolean add(News newNews);
    public boolean update(News news);
    public boolean delete(long Id);
    public ClientList list(NewsFilter filter);
    public News current(long newsId);
    public Resource loadFileAsResource(long newsId);
    public boolean delNewsImage(long newsId);
}
