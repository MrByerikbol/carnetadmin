package com.banqtech;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.HashMap;
import java.util.List;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.banqtech.core.config.CommonsDbcp;
import com.google.gson.Gson;

public class JsonFileReader {
	
	public JsonFileReader() throws Exception{
		
	}
	
	public static void main(String[] args) throws Exception  {
		JSONParser parser = new JSONParser();
		
		Object object = parser.parse(new FileReader("D:\\works\\suntrans\\initial_db\\ports.json"));
		JSONArray cities = (JSONArray)object;
//		county_code - code 
//		dyn_station_name - text 
//		station_code - value 
		String fields = "country_code,dyn_station_name,station_code";
		String valuestr = null;
		//System.out.println("test of length "+fields.split(",").length);
		
		for(int s=0;s<fields.split(",").length;s++) {
			if(valuestr==null) {
				valuestr="?";
			}
			else {
				valuestr=valuestr+",?";
			}
		}
		System.out.println(valuestr);
		String main_insert_query="INSERT INTO sys_dyn_station ( "+fields+" ) VALUES ("+valuestr+")";
		
		Connection con=CommonsDbcp.getDataSource().getConnection();
		PreparedStatement pstmt=con.prepareStatement(main_insert_query);
		con.setAutoCommit(false);
		int checker = 0;
		int cities_length = cities.size();
		int batch_dozen = 0;
		int dozen_must_be = cities_length%100==0 ? cities_length/100 : (cities_length/100)+1;
		for(Object city:cities) {
			try {
				JSONObject jsonObj =  (JSONObject)city;
				//System.out.println(jsonObj.get("name").toString());
				pstmt.setString(1,jsonObj.get("code").toString());
				pstmt.setString(2,jsonObj.get("text").toString());
				pstmt.setString(3,jsonObj.get("value").toString());
				pstmt.addBatch();
				checker++;
				if(checker==100) {
					int[] result = pstmt.executeBatch();
					
					con.commit();
					batch_dozen++;
					checker=0;
				}
				if((dozen_must_be-1)==batch_dozen) {
					int[] result = pstmt.executeBatch();
					con.commit();
				}
			}
			catch(Exception e) {
				e.printStackTrace();
				//continue;
			}
			
		}
	}	
}
