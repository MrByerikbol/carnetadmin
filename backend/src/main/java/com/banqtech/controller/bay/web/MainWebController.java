package com.banqtech.controller.bay.web;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.model.core.DeliveryProduct;
import com.banqtech.model.core.ProductCategory;
import com.banqtech.service.bay.web.WebService;
@RestController()
@RequestMapping("/web")
public class MainWebController {
	@Autowired
	WebService webService;
	@GetMapping(value = "/cats")
	public List<ProductCategory> getHomeCats(HttpServletRequest request){
		return webService.getHomeProducCategories();
	}
	@GetMapping(value = "/lastproducts")
	public List<DeliveryProduct> lastProducts(HttpServletRequest request){
		return webService.getHomeLastProducts();
	}
	@GetMapping(value = "/lastmebelers")
	public List<DeliveryProduct> lastMebelers(HttpServletRequest request){
		return webService.getHomeMebelers();
	}
	@GetMapping(value = "/productsbycat/{catId}/{pageNumber}/{itemsPerPage}/{beginPrice}/{endPrice}")
	public List<DeliveryProduct> getProductsByCat(@PathVariable long catId,
				@PathVariable int pageNumber,@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice){
		//System.out.println("beginPrice : "+beginPrice + " endPrice: "+endPrice);
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		return webService.getProductsByCategory(catId, pageNumber,itemsPerPage,dbBeginPrice,dbEndPrice);
	}
	@GetMapping(value = "/catpagecount/{catId}/{itemsPerPage}/{beginPrice}/{endPrice}")
	public long getCategoryProductPageCount(@PathVariable long catId,
				@PathVariable int itemsPerPage,
				@PathVariable double beginPrice,@PathVariable double endPrice){
		double dbBeginPrice = (beginPrice >0 && endPrice>0) ?  beginPrice : -1;
		double dbEndPrice = (beginPrice >0 && endPrice>0) ?  endPrice : -1;
		
		return webService.getCategoryPageCount(catId, itemsPerPage,dbBeginPrice,dbEndPrice);
	}
	
	@GetMapping(value = "/currentproduct/{productId}/{userId}")
	public Map<String,Object> getCurrentProduct(@PathVariable long productId,@PathVariable long userId){
		System.out.println("request for getting current product info davaite");
		return webService.getCurrentProduct(productId, userId);
	}
	
	
}
