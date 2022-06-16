package com.banqtech.model.carnet.news;
import com.banqtech.model.ClientList;
import com.banqtech.service.core.FileStorageService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@RestController
@RequestMapping("/admin/carnet/news")
public class NewsHttpRequest {
    @Autowired
    JdbcTemplate template;
    @Autowired
    FileStorageService fileService;
    @GetMapping("/{newsId}")
    public News currentWareHouse(@PathVariable long newsId){
        return currentNewsImpl(new NewsCoreSQL(template),newsId);
    }
    public News currentNewsImpl(NewsCore core, long newsId){
        return core.current(newsId);
    }
    @PostMapping("/list")
    public ClientList wareHouseListReq(@RequestBody NewsFilter filter){
        return newsListImpl(filter,new NewsCoreSQL(template));
    }
    public ClientList newsListImpl(NewsFilter filter, NewsCore core){
        return core.list(filter);
    }
    @PostMapping()
    public String addNews(@RequestParam("newsImage") MultipartFile[] file, @RequestParam("newsInfo") String n) throws Exception{
        ObjectMapper objectMapper = new ObjectMapper();
        News news = objectMapper.readValue(n, News.class);
        if(file!=null){
            if(file.length>0 && !file[0].getOriginalFilename().isBlank()){
                String imagePath = fileService.storeFile(file[0]);
                news.setImagePath(imagePath);
            }
        }
        return addNewsImpl(news,new NewsCoreSQL(template)) ? "success" : "error";
    }
    public boolean addNewsImpl(News n , NewsCore core ){
        return core.add(n);
    }
    @PostMapping("/update")
    public String updateNews(@RequestParam("newsImage") MultipartFile[] file, @RequestParam("newsInfo") String newsJSON) throws Exception{
        ObjectMapper objectMapper = new ObjectMapper();
        News n = objectMapper.readValue(newsJSON, News.class);
        if(n.getImagePath()!=null && n.getImagePath().length()>0){
            if(file!=null && file.length>0 && !file[0].getOriginalFilename().isBlank()){//delete old image
                boolean delResult = new NewsCoreSQL(template,fileService).delNewsImage(n.getNewsId());
                System.out.println("IS OLD IMAGE DELETED "+delResult);
            }
        }
        System.out.println("ote hizih "+file[0].getOriginalFilename());
        if (file.length>0 && !file[0].getOriginalFilename().isBlank()){
            String imagePath = fileService.storeFile(file[0]);
            n.setImagePath(imagePath);
        }
        return updateNewsImpl(n,new NewsCoreSQL(template)) ? "success" : "error";
    }
    public boolean updateNewsImpl(News n , NewsCore core ){
        return core.update(n);
    }
    @DeleteMapping("/{newsId}")
    public String deleteNews(@PathVariable long newsId){
        return deleteNewsImpl(newsId,new NewsCoreSQL(template,fileService)) ? "success" : "error";
    }
    public boolean deleteNewsImpl(long newsId,NewsCore core) {
        return core.delete(newsId);
    }
    @DeleteMapping("/delimage/{newsId}")
    public String delNewsImage(@PathVariable long newsId ){
        return new NewsCoreSQL(template,fileService).delNewsImage(newsId) ? "success" : "error";
    }
}
