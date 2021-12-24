package com.banqtech.model.bay;

import java.io.Serializable;
import java.util.List;

public class ProductRef implements Serializable{
	private long refId ;
	private String refName ;
	private long catId ;
	private String colorCode;
	private String catCode;
	private String measureCode;
	private String colorImage ;
	private List<Long> colorCats;
	private int isMenu;
	private String menuName;
	public long getRefId() {
		return refId;
	}
	public void setRefId(long refId) {
		this.refId = refId;
	}
	public String getRefName() {
		return refName;
	}
	public void setRefName(String refName) {
		this.refName = refName;
	}
	public long getCatId() {
		return catId;
	}
	public void setCatId(long catId) {
		this.catId = catId;
	}
	public String getColorCode() {
		return colorCode;
	}
	public void setColorCode(String colorCode) {
		this.colorCode = colorCode;
	}
	public String getCatCode() {
		return catCode;
	}
	public void setCatCode(String catCode) {
		this.catCode = catCode;
	}
	public String getMeasureCode() {
		return measureCode;
	}
	public void setMeasureCode(String measureCode) {
		this.measureCode = measureCode;
	}
	public String getColorImage() {
		return colorImage;
	}
	public void setColorImage(String colorImage) {
		this.colorImage = colorImage;
	}
	public List<Long> getColorCats() {
		return colorCats;
	}
	public void setColorCats(List colorCats) {
		this.colorCats = colorCats;
	}
	public int getIsMenu() {
		return isMenu;
	}
	public void setIsMenu(int isMenu) {
		this.isMenu = isMenu;
	}
	public String getMenuName() {
		return menuName;
	}
	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}
	
	
	
}
