package com.banqtech.service.bay;
import java.io.File;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;

import com.banqtech.config.core.FileStorageProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.banqtech.exception.bay.FileStorageException;
import com.banqtech.exception.bay.MyFileNotFoundException;
import com.banqtech.model.bay.ProductImage;
import com.banqtech.model.core.DeliveryProduct;
import com.banqtech.service.bay.web.WebService;
import com.banqtech.service.core.BanqtechCoreService;
import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class ProductService {
	private final Path fileStorageLocation;
	@Autowired
	BanqtechCoreService coreService;
	@Autowired
	WebService webService;
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
    public ProductService(FileStorageProperties fileStorageProperties) {
        this.fileStorageLocation = Paths.get(fileStorageProperties.getUploadDir())
                .toAbsolutePath().normalize();
        try {
        	System.out.println("the folder will accomplish");
        	
            Files.createDirectories(this.fileStorageLocation);
        } 
        catch (Exception ex) {
            throw new FileStorageException("Suretterdi sahtaitin folderdi sahtai almai hoidih.", ex);
        }
    }
	public String saveProduct(MultipartFile[] files , String productInfo) {
		try {
			if(fileValidator(files)){
				//it is the time 
				ObjectMapper mapper = new ObjectMapper();
				DeliveryProduct newProduct = mapper.readValue(productInfo, DeliveryProduct.class);
				if(newProduct.getId()==0) {
					coreService.saveObject(newProduct);
				}
				else {
					String hql="from DeliveryProduct where id=?0";
					DeliveryProduct uProduct=(DeliveryProduct)coreService.getCurrentById(hql, newProduct.getId());
					uProduct.setProductPrice(newProduct.getProductPrice());
					uProduct.setProductName(newProduct.getProductName());
					uProduct.setProductOutPrice(newProduct.getProductOutPrice());
					uProduct.setCatId(newProduct.getCatId());
					uProduct.setMeasureId(newProduct.getMeasureId());
					uProduct.setColorId(newProduct.getColorId());
					uProduct.setUserId(newProduct.getUserId());
					uProduct.setDescription(newProduct.getDescription());
					uProduct.setDescriptionRu(newProduct.getDescriptionRu());
					uProduct.setKeyWords(newProduct.getKeyWords());
					
					
					coreService.updateObject(uProduct);
				}
				if(newProduct.getId()>0) {
					//now we can upload the images 
					System.out.println("iishee shaagaad orood irlee gj ");
					Path newPath = Paths.get(fileStorageLocation.toAbsolutePath().toString());
					
    	            for(MultipartFile file : files){
    	            	String fileName = file.getOriginalFilename();
    	            	System.out.println("ene herev bolj baival tegeedl no shvv de ");
    	            	Path targetLocation = newPath.resolve(fileName);
        	            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);
                    	String renamedName=coreService.getRenamedName(fileName);
                    	Files.move(targetLocation, targetLocation.resolveSibling(renamedName));
//                    	String delQuery = " delete from bay_product_image where product_id = ? ";
//                    	jdbcTemplate.update(delQuery,new Object[] {newProduct.getId()});
                    	ProductImage productImage = new ProductImage();
                    	productImage.setImagePath(renamedName);
                    	productImage.setProductId(String.valueOf(newProduct.getId()));
                    	coreService.saveObject(productImage);
                    	
                    	//watermarking the product image
                    	Resource resource = loadFileAsResource(productImage.getImageId());
                    	String firstName=jdbcTemplate.queryForObject("select firstname from banqtechcore_user where id=?",new Object[] {newProduct.getUserId()},String.class);
        				File wfile = resource.getFile();
        				webService.waterMarkImage("www.baybesik.kz",firstName ,wfile, wfile, coreService.getFileExtension(renamedName));
        				
    	            }
    	            return "success";
				}
				return "unKnownError";
			}
			else {
				return "inValidFile";
			}
		}
		catch(Exception e) {
			e.printStackTrace();
			return "error";
		}
		
    }
	//delete productimage 
	public boolean deleteProductImage(long imageId) {
		try {
			String sql = "select image_path from bay_product_image where image_id = ?";
			String imageName = jdbcTemplate.queryForObject(sql, new Object[] {imageId},String.class);
			Path mainDir = Paths.get(fileStorageLocation.toAbsolutePath().toString());
			Path currentFile = mainDir.resolve(imageName);
			if(!Files.isDirectory(currentFile)) {
				boolean delResult = Files.deleteIfExists(currentFile);
				System.out.println("product image delete result "+delResult);
			}
			String delQuery = "delete from bay_product_image where image_id = ?";
			jdbcTemplate.update(delQuery,new Object[] {imageId});
			return true;
		}
		catch(Exception e ) {
			e.printStackTrace();
			return false;
		}
	}
	public boolean deleteProductImageByProductId(long productId) {
		try {
			String sql = " select image_id from bay_product_image where product_id = ? ";
			List<Map<String,Object>> images = jdbcTemplate.queryForList(sql,new Object[] {productId});
			for(Map map:images) {
				deleteProductImage(Long.valueOf(map.get("image_id").toString()));
			}
			return true;
			
		}
		catch(Exception e) {
			System.err.println("baraanii zurag ustah uyed aldaa garlaa");
			return false;
		}
	}
	public boolean fileValidator(MultipartFile[] files) {
		try {
			for(MultipartFile f:files) {
				
				long expectedSizeInBytes = 1024 * 1024 * 50;
	        	long sizeInBytes = f.getSize();
	        	if(sizeInBytes>expectedSizeInBytes) {
	        		return false;
	        	}
	        	
	            // Check if the file's name contains invalid characters
	        	String fileName = StringUtils.cleanPath(f.getOriginalFilename());
	            if(fileName.contains("..")) {
	            	return false;
	            }
	           
	            String ext1 = coreService.getFileExtension(fileName);
	            if(ext1.isEmpty()) {
	            	return false;
	            }
			}
				
			
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}

    public Resource loadFileAsResource(long imageId) {
        try {
        	String imageQuery = " select image_path from bay_product_image where image_id = ? ";
    		String fileName =jdbcTemplate.queryForObject(imageQuery, new Object[] {imageId} ,String.class);
            Path filePath = this.fileStorageLocation.resolve(fileName).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            
            if(resource.exists()) {
                return resource;
            } else {
                throw new MyFileNotFoundException("file taua almadih goy " + fileName);
              
            }
        } catch (MalformedURLException ex) {
            throw new MyFileNotFoundException("File taua almadih " , ex);
        }
    }
   
}
