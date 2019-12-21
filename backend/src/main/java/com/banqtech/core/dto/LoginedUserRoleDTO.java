package com.banqtech.core.dto;

public class LoginedUserRoleDTO {
	private long roleId =  0;
	private String roleName =  null;
	public long getRoleId() {
		return roleId;
	}
	public void setRoleId(long roleId) {
		this.roleId = roleId;
	}
	public String getRoleName() {
		return roleName;
	}
	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
}
