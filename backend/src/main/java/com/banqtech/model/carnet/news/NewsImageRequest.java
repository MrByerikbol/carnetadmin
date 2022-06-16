package com.banqtech.model.carnet.news;

import com.banqtech.service.core.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
@RestController()
@RequestMapping("/newsimage")
public class NewsImageRequest {
    @Autowired
    JdbcTemplate template;
    @Autowired
    FileStorageService fileService;
    @GetMapping(value = "/{newsId}")
    public ResponseEntity<Resource> getProductImage(@PathVariable long newsId, HttpServletRequest request){
        Resource resource = fileResource(new NewsCoreSQL(template,fileService),newsId);
        String contentType = null;
        try {
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
        } catch (IOException ex) {
            System.err.println("Could not determine file type.");
        }
        if(contentType == null) {
            contentType = "application/octet-stream";
        }
        return ResponseEntity
                .ok()
                .contentType(MediaType.IMAGE_JPEG)//MediaType.IMAGE_JPEG
                .body(resource);
    }
    public Resource fileResource(NewsCore c,long newsId){
        return c.loadFileAsResource(newsId);
    }
}
