package com.banqtech.model.carnet.forum;

import com.banqtech.model.ClientList;
import com.banqtech.model.carnet.news.News;
import com.banqtech.model.carnet.news.NewsFilter;

public interface ForumCategoryCore {
    public boolean add(ForumCategory fc);
    public boolean update(ForumCategory fc);
    public boolean delete(long Id);
    public ClientList list(ForumFilter filter);
    public ForumCategory current(long id);
}
