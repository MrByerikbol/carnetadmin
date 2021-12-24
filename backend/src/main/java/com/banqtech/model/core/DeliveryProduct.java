
package com.banqtech.model.core;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.banqtech.model.bay.DelProductDetail;
import com.banqtech.model.bay.ProductImage;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "del_delivery_product")
public class DeliveryProduct {
	
	private long id ;
	private String productName ;
	private String productNameRu;
	private double productPrice;
	
	private List<DeliveryProductRel> vDeliveries;
	private List<WareHouseProductRel> vWareHouses;
	private List<WareHouseProductOutRel> vOutWareHouses;
	private List<WareHouseProductStaticRel> vStaticWareHouses;
	private List<DelProductDetail> vDelProductRels ;
	private List<ProductImage> productImages ;
	private ProductCategory category;
	private String description ;
	private String descriptionRu;
	
	private String catId ;
	private String measureId ;
	private String colorId ;
	private User user ;
	private String userId;
	
	private double productOutPrice;
	
	private String keyWords;
	private String fileList ;
	private String categoryName ;
	private String images;
	@Id
    @GeneratedValue(strategy= GenerationType.AUTO)
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	@Column(name="product_name")
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	@Column(name="product_price")
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="deliveryProduct", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DeliveryProductRel> getvDeliveries() {
		return vDeliveries;
	}
	public void setvDeliveries(List<DeliveryProductRel> vDeliveries) {
		this.vDeliveries = vDeliveries;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="deliveryProduct", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<WareHouseProductRel> getvWareHouses() {
		return vWareHouses;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="cat_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public ProductCategory getCategory() {
		return category;
	}
	
	public void setCategory(ProductCategory category) {
		this.category = category;
	}
	public void setvWareHouses(List<WareHouseProductRel> vWareHouses) {
		this.vWareHouses = vWareHouses;
	}
	@Column(name="cat_id")
	public String getCatId() {
		return catId;
	}
	public void setCatId(String catId) {
		this.catId = catId;
	}
	
	@Column(name="product_out_price")
	public double getProductOutPrice() {
		return productOutPrice;
	}
	public void setProductOutPrice(double productOutPrice) {
		this.productOutPrice = productOutPrice;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="product", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<WareHouseProductOutRel> getvOutWareHouses() {
		return vOutWareHouses;
	}
	public void setvOutWareHouses(List<WareHouseProductOutRel> vOutWareHouses) {
		this.vOutWareHouses = vOutWareHouses;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="product", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<WareHouseProductStaticRel> getvStaticWareHouses() {
		return vStaticWareHouses;
	}
	public void setvStaticWareHouses(List<WareHouseProductStaticRel> vStaticWareHouses) {
		this.vStaticWareHouses = vStaticWareHouses;
	}
	@OneToMany(fetch=FetchType.LAZY, mappedBy="product", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("id asc")
	public List<DelProductDetail> getvDelProductRels() {
		return vDelProductRels;
	}
	public void setvDelProductRels(List<DelProductDetail> vDelProductRels) {
		this.vDelProductRels = vDelProductRels;
	}
	
	
	@OneToMany(fetch=FetchType.LAZY, mappedBy="product", cascade={javax.persistence.CascadeType.ALL}, orphanRemoval=false)
    @OrderBy("image_id asc")
	public List<ProductImage> getProductImages() {
		return productImages;
	}
	public void setProductImages(List<ProductImage> productImages) {
		this.productImages = productImages;
	}
	@Column(name = "measure_id")
	public String getMeasureId() {
		return measureId;
	}
	public void setMeasureId(String measureId) {
		this.measureId = measureId;
	}
	@Column(name = "color_id")
	public String getColorId() {
		return colorId;
	}
	public void setColorId(String colorId) {
		this.colorId = colorId;
	}
	
	@Column(name = "user_id")
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id", referencedColumnName="id", nullable=false, insertable=false, updatable=false)
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	@Column(name = "description_ru")
	public String getDescriptionRu() {
		return descriptionRu;
	}
	public void setDescriptionRu(String descriptionRu) {
		this.descriptionRu = descriptionRu;
	}
	
	@Column(name = "product_name_ru")
	public String getProductNameRu() {
		return productNameRu;
	}
	public void setProductNameRu(String productNameRu) {
		this.productNameRu = productNameRu;
	}
	
	@Column(name = "key_words")
	public String getKeyWords() {
		return keyWords;
	}
	public void setKeyWords(String keyWords) {
		this.keyWords = keyWords;
	}
	
	@Transient
	@JsonIgnore
	public String getFileList() {
		return fileList;
	}
	public void setFileList(String fileList) {
		this.fileList = fileList;
	}
	@Transient
	@JsonIgnore
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	@Transient
	public String getImages() {
		return images;
	}
	public void setImages(String images) {
		this.images = images;
	}
	
}
