package com.banqtech.controller.core;

public class StringTestProgram {
	public static void main (String[] args) {
		String test = "ene bol busgui bsp chinin bsp zurag blbb bsp ppp bsp ";
		
		//StringBuilder builder = new StringBuilder(test);
		
		String[] splitted = test.split("bsp");
		
		String newStr=null;
		
		if(splitted.length>0) {
			
			for(int i = 0; i<splitted.length;i++) {
				String indexstr = splitted[i];
				
				System.out.println(indexstr);
				
				if(newStr==null) {
					newStr=indexstr+" haha ";
				}
				else {
					if(i==1) {
						newStr=newStr+indexstr;
					}
					else {
						newStr=newStr+" haha "+indexstr;
					}
					
					/*if(i==splitted.length-1) {
						newStr=newStr+indexstr;
					}
					else {
						newStr=newStr+splitted[i+1];
					}*/
					
					
				}
			}
		}
		
		System.out.println("==========");
		
		System.out.println("result::==>  "+newStr);
	}

}
