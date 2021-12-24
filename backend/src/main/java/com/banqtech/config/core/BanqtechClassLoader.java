package com.banqtech.config.core;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class BanqtechClassLoader extends ClassLoader{
	public String getCommonKendoGridQuery (String className,String queryfieldname ) {
		try {
			String fieldQueryString=null;
			// shineer java class unshigch uusglee 
			ClassLoader classLoader = this.getClass().getClassLoader();
			//hussen classaa nereer n duudah 
			Class loadedClass = classLoader.loadClass(className);
			
			// Baiguulagchaarn shine instance uusgej bna 
			Constructor constructor = loadedClass.getConstructor();
			Object classObject = constructor.newInstance();
			

			if(queryfieldname!=null) {
				//static field iin utga avah
				Field queryField = loadedClass.getDeclaredField(queryfieldname);
				queryField.setAccessible(true);
				if(queryField.isAccessible()) {
					fieldQueryString = queryField.get(null).toString();
				}
			}
			
			
			
			//tuhain querygee avdag method {huuchin ashigaldag blaa}
			//Method querymethod = loadedClass.getMethod("getListquery");		
			//String query = querymethod.invoke(classObject).toString();
			//shaardlagatai tohioldold parameter damjuuldag yum hiinee
			//System.out.println("fieldquery "+fieldQueryString);
			return fieldQueryString;
			
			
		}
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		

	}
	public Object getObjectByName(String classPath) {
		try {
			// shineer java class unshigch uusglee 
			ClassLoader classLoader = this.getClass().getClassLoader();
			//hussen classaa nereer n duudah 
			Class loadedClass = classLoader.loadClass(classPath);
			
			// Baiguulagchaarn shine instance uusgej bna 
			Constructor constructor = loadedClass.getConstructor();
			Object classObject = constructor.newInstance();
			return classObject;
		}
		catch(Exception e) {
			System.err.println("an error occured when getting object via path "+e.getMessage());
			return null;
		}
	}
	public Class getClassByName (String classPath) {
		try {
			// shineer java class unshigch uusglee 
			ClassLoader classLoader = this.getClass().getClassLoader();
			//hussen classaa nereer n duudah 
			Class loadedClass = classLoader.loadClass(classPath);
			return loadedClass;
		}
		catch(Exception e) {
			e.printStackTrace();
			System.err.println("an error occured when getting class by name "+e.getMessage());
			return null;
			
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
