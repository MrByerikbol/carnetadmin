package com.banqtech.config.core;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.service.bay.ProductService;
import com.banqtech.service.bay.web.WebService;
import com.banqtech.service.core.BanqtechCoreService;
@RestController()
@RequestMapping("/publicimage")
public class PublicImageController {
	@Autowired
	ProductService productService;
	@Autowired
	FileStorageProperties fileStorageProperties;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	WebService webService;
	
	@GetMapping(value = "/getimage/{imageId}")
	public ResponseEntity<Resource> getProductImage(@PathVariable long imageId,HttpServletRequest request){
		//System.out.println("the image request is came ");
		// Load file as Resource
        Resource resource = productService.loadFileAsResource(imageId);
        // Try to determine file's content type
        String contentType = null;
        try {
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
        } catch (IOException ex) {
            System.err.println("Could not determine file type.");
        }

        // Fallback to the default content type if type could not be determined
        if(contentType == null) {
            contentType = "application/octet-stream";
        }

        return ResponseEntity
                .ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
	}
	@GetMapping(value = "/avatar/{imageName}")
	public ResponseEntity<Resource> getProductImage(@PathVariable String imageName,HttpServletRequest request) throws Exception{
		//System.out.println("the image request is came ");
		if(imageName==null) {
			return null;
		}
		// Load file as Resource
		Path filePath = Paths.get(fileStorageProperties.getUploadDir()+"/avators").toAbsolutePath().normalize().resolve(imageName);
        Resource resource = new UrlResource(filePath.toUri());
        // Try to determine file's content type
        String contentType = null;
        try {
            contentType = request.getServletContext().getMimeType(resource.getFile().getAbsolutePath());
        } catch (IOException ex) {
            System.err.println("Could not determine file type.");
        }

        // Fallback to the default content type if type could not be determined
        if(contentType == null) {
            contentType = "application/octet-stream";
        }

        return ResponseEntity
                .ok()
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
	}
//	@GetMapping(value = "/watermark")
//	public void doWaterMarkImages() {
//		try {
//			String query = " select \r\n"
//					+ "i.image_id as imageId , \r\n"
//					+ "i.image_path as imagePath , \r\n"
//					+ "u.firstname as firstName \r\n"
//					+ "from \r\n"
//					+ "	bay_product_image i	\r\n"
//					+ "	left join del_delivery_product p on p.id=i.product_id\r\n"
//					+ "	left join banqtechcore_user u on u.id=p.user_id\r\n"
//					+ "		group by i.image_id ";
//			
//			List<Map<String,Object>> images = jdbcTemplate.queryForList(query); 
//			for (Map<String,Object> map:images) {
//				long imageId = Long.valueOf(map.get("imageId").toString());
//				String imagePath = map.get("imagePath").toString();
//				String firstName = map.get("firstName").toString();
//				String ext=coreService.getFileExtension(imagePath);
//				
//				Resource resource = productService.loadFileAsResource(imageId);
//				
//				File file = resource.getFile();
//				webService.waterMarkImage("www.baybesik.kz",firstName ,file, file, ext);
//				
//			}
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
