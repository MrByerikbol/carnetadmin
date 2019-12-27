package com.banqtech.model.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ClientMenu implements Serializable{
	private long id = 0;
	private String icon = null;
	private List<Menu> children = new ArrayList<Menu>();
	private String name = null;
	private int title =  0;
	private String url =null;
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getIcon() {
		return icon;
	}
	public void setIcon(String icon) {
		this.icon = icon;
	}
	public List<Menu> getChildren() {
		return children;
	}
	public void setChildren(List<Menu> children) {
		this.children = children;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getTitle() {
		return title;
	}
	public void setTitle(int title) {
		this.title = title;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	
}
