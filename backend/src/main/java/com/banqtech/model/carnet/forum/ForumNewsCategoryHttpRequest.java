package com.banqtech.model.carnet.forum;
import com.banqtech.model.ClientList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/admin/carnet/forum")
public class ForumNewsCategoryHttpRequest {
    @Autowired
    JdbcTemplate template;
    @GetMapping("/{catId}")
    public ForumCategory currentForumCategory(@PathVariable long catId){
        return currentForumCategoryImpl(new ForumCategoryCoreSQL(template),catId);
    }
    public ForumCategory currentForumCategoryImpl(ForumCategoryCore core, long catId){
        return core.current(catId);
    }
    @PostMapping("/list")
    public ClientList forumCategoryListReq(@RequestBody ForumFilter filter){
        return categoryListImpl(filter,new ForumCategoryCoreSQL(template));
    }
    public ClientList categoryListImpl(ForumFilter filter, ForumCategoryCore core){
        return core.list(filter);
    }
    @PostMapping()
    public String addForumCategory(@RequestBody ForumCategory category){
        return addForumCategoryImpl(category,new ForumCategoryCoreSQL(template)) ? "success" : "error";
    }
    public boolean addForumCategoryImpl(ForumCategory n,ForumCategoryCore core){
        return core.add(n);
    }

    @PostMapping("/update")
    public String updateForumCategory(@RequestBody ForumCategory category){
        return updateForumCategoryImpl(category,new ForumCategoryCoreSQL(template)) ? "success" : "error";
    }
    public boolean updateForumCategoryImpl(ForumCategory n , ForumCategoryCore core ){
        return core.update(n);
    }
}
