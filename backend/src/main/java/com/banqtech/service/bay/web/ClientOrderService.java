package com.banqtech.service.bay.web;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.apache.commons.codec.binary.Base64;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Transactional
public class ClientOrderService {
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	SimpleDateFormat defaultDateFormat;
	@Autowired
	RestTemplate restTemplate;
	private static final String AUTHENTICATION_URL = "http://localhost:8080/oauth/token";
	public String LoginToSystem() throws Exception {
		
		String auth = "devglan-client:devglan-secret";
		byte[] encodedAuth = Base64.encodeBase64(
		  auth.getBytes(StandardCharsets.ISO_8859_1));
		String authHeader = "Basic " + new String(encodedAuth);	
		final HttpUriRequest request = RequestBuilder.post()
            .setUri(AUTHENTICATION_URL)
            .setHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8")
            //.setHeader("Accept", "application/json")
            .setHeader("Authorization", authHeader)
            .addParameter("username", "admin@gmail.com")
            .addParameter("password", "online")
            .addParameter("grant_type", "password")
            .addParameter("scope", "read write")
            .build();
        final HttpClient client = HttpClientBuilder.create().build();
        final HttpResponse response = client.execute(request);
        final HttpEntity entity = response.getEntity();
        JSONObject obj = new JSONObject(EntityUtils.toString(entity));
        String accessToken=obj.get("access_token").toString();
        return accessToken;
	}
	
	public String postWareHouseUsers(String json) {
		try {
			List<Map<String,Object>> l
				= jdbcTemplate.queryForList("select system_ip as address from bay_raskroi_info where is_post_user = ?",
					new Object[] {1});
			CloseableHttpClient client = HttpClients.createDefault();
			for (Map m:l) {
			    HttpPost httpPost = new HttpPost(m.get("address").toString()+"/admin/core/postuser");

			    
			    StringEntity entity = new StringEntity(json);
			    httpPost.setEntity(entity);
			    httpPost.setHeader("Accept", "application/json");
			    httpPost.setHeader("Content-type", "application/json");
			    httpPost.setHeader("Authorization", "Bearer "+LoginToSystem());
			    CloseableHttpResponse response = client.execute(httpPost);
			    System.out.println("busguin zurag new version "+response.getStatusLine().getStatusCode());
			}
			

		    client.close();
		    return "success";
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	public Object doHttpClientPost(String url , String jsn) {
		try {
			
			return "success";
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	
	
}
