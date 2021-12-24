package com.banqtech.dao.core;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedCaseInsensitiveMap;

import com.banqtech.config.core.BanqtechClassLoader;
import com.banqtech.model.core.DataSourceResult;
@Repository("banqtechcorenativedao")
@SuppressWarnings("rawtypes")
@Transactional
public class BanqtechCoreNativeDAOImpl implements BanqtechCoreNativeDAO{
	@Autowired
	public JdbcTemplate jdbctemplate;
	private static BanqtechClassLoader classLoader = new BanqtechClassLoader();
	
	@SuppressWarnings("unused")
	public class ObjectRowMapper implements RowMapper<Object> {
        @Override
        public Object mapRow(ResultSet resultSet, int i) throws SQLException {
            return resultSet;
        }
    }

	public List getNativeListSP(String query) {
		try {
			SimpleJdbcCall call = new SimpleJdbcCall(jdbctemplate).withProcedureName(query);
			Map<String, Object> resultMap = call.execute();
		
			List array = (List)resultMap.get("#result-set-1");
			return array;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public boolean deleteRecord(String deleteQuery , Object[] params) {
		try {
			int rows = jdbctemplate.update(deleteQuery,params);
			System.out.println(rows + "ROWS REMOVED FROM DATABASE");
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	public void updateRecord(String updateQuery , Object[] params ){
		try {
			int rows = jdbctemplate.update(updateQuery,params);
			//System.out.println("ene bol mash chuhal shvv "+ jdbctemplate.getDataSource().getConnection().getAutoCommit());
			System.out.println(rows + "ROWS UPDATED FROM DATABASE");
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
		
		
	
	public boolean deleteRecordByMultiParam(String query , Object[] params , int[] types) {
		try {
			int rows = jdbctemplate.update(query,params,types);
			System.out.println(rows + "ROWS REMOVED FROM DATABASE BY MULTI PARAM");
			return true;
		}
		catch(Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public List getNativeList(String query,Object[] queryparameters) {
		try {
			List result = jdbctemplate.queryForList(query,queryparameters);
			
			//System.out.println(new Gson().toJson(result));
			
			return result;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	//query for counting
	public Object getCurrentObject(String query , Object[] queryparameters) {
		try {
			Object o = jdbctemplate.queryForObject(query, queryparameters,Long.class);
			if(o!=null) {
				Long j = Long.parseLong(o.toString());
				return j;
			}
			
			//System.out.println("test "+j);
			return 1;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	public Long queryForLong(String query , Object[] queryparameters) {
		try {
			Object o = jdbctemplate.queryForObject(query, 
					queryparameters,Long.class);
			
			Long j = Long.parseLong(o.toString());
			return j;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	
	public Object getBanqtechCurrentObject(String query , Object[] queryparameters) {
		try {
			Object o = jdbctemplate.queryForObject(query, queryparameters,Object.class);			
			//System.out.println("test "+new Gson().toJson(o));
			return o;
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	
	
	@SuppressWarnings("unchecked")
	public DataSourceResult getGeneralKendoGridData(String jsonString,Object[] queryparameters) {
		try {
			JSONObject obj = new JSONObject(jsonString);
    		String className = obj.getString("classname");
    		String queryfield = obj.getString("queryfield");
    		
    		BanqtechClassLoader loader = new BanqtechClassLoader();
    		String queryString = loader.getCommonKendoGridQuery(className,queryfield);
    		
    		//begining of the query parameter
    		
    		String conditionString=null;
    		
    		if(obj.has("banqtechqueryparams")) {
    			
    			JSONObject queryparams = obj.getJSONObject("banqtechqueryparams");
    			if(queryparams.has("stringp")) { // querystring params
    				System.out.println("stringp bna ");
    				String queryStringUpdateByQparams = null;
    				JSONArray stringp=queryparams.getJSONArray("stringp");
    				System.out.println("stringp count "+stringp.length());
    				if (stringp.length()>0) {
    					String[] splitted=queryString.split("bq_sepp");
    					System.out.println("splitted count "+splitted.length);
    					if(splitted.length>0) {
    						if(splitted.length==stringp.length()+1) {
    							
    							for(int i =0;i<splitted.length;i++) {
    								String indexstr=splitted[i];
    								if(queryStringUpdateByQparams==null) {
    									queryStringUpdateByQparams=indexstr+stringp.get(i);
    								}
    								else {
    									if(i==1) {
    										queryStringUpdateByQparams=queryStringUpdateByQparams+indexstr;
    									}
    									else {
    										queryStringUpdateByQparams=queryStringUpdateByQparams+stringp.get(i-1)+indexstr;
    									}
    								}
    							}	
        					}
        					else {
        						System.err.println("query string iin parameteriin too zurj bna !!!");
        						return null;
        					}
    					}
    					else {
    						System.err.println("Parameter damjuulah bolomjgui query bna !!!");
    						return null;
    					}
    					if(queryStringUpdateByQparams!=null) {
    						queryString=queryStringUpdateByQparams;
    					}
    				}
    			}
    			if(queryparams.has("conditionp")) { //conditionparams
    				JSONArray conditionparams = queryparams.getJSONArray("conditionp");
    				if(conditionparams.length()>0) {
    					for(int j = 0;j<conditionparams.length();j++) {
    						if(conditionString==null) {
    							conditionString=conditionparams.getString(j);
    						}
    						else {
    							conditionString=conditionString+" AND "+conditionparams.getString(j);
    						}
    					}
    				}
    			}
    		}
    		//end of the query parameter
    		
		    List l = null;
		    int page = 0;
		    int take = 0;
		    String limitstring = null;
		    if (obj.has("page") && obj.has("take")) {
		    	page =  obj.getInt("page")-1;
		    	take=obj.getInt("take");
		    }
		    DataSourceResult result = new DataSourceResult();
		    
		    
		    if(conditionString!=null) {
		    	if(queryString.toUpperCase().contains("WHERE")) {
		    		queryString=queryString+" AND " +conditionString;
		    	}
		    	else {
		    		queryString=queryString+" WHERE " +conditionString;
		    	}
		    	
		    	
		    }
		    
		    
		    
		    String countQueryString = "SELECT COUNT(*) from  ( "+queryString+" ) b ";
		    
		   
		    
		    if (take>0) {
		    	page = page*take;
		    	limitstring = "LIMIT " +page+ ", "+ take +"";
		    }
		   
		    
		    //LOGIC 
		    //"filter":{"logic":"and","filters":[{"value":"hic","operator":"startswith","field":"name","ignoreCase":true}]}}
		    
		    String mainQueryString = "SELECT * FROM ( "+queryString+" ) b ";
		    
		    if(obj.has("filter")) {
		    	if(!obj.isNull("filter")) {
		    		JSONObject filter = obj.getJSONObject("filter");
			    	if (filter.has("filters")) {
			    		
			    		JSONArray filters = filter.getJSONArray("filters");
			    		String conditionstring = "WHERE";
			    		if (filters.length()>0) {
			    			for(int b = 0;b<filters.length();b++) {
			    				JSONObject filterobject  = filters.getJSONObject(b);
			    				if (filterobject.has("value") && filterobject.has("operator") && filterobject.has("field")) {
			    					String field = filterobject.getString("field");
			    					String value = filterobject.getString("value");
			    					String operator = filterobject.getString("operator");
			    					
			    					if ("WHERE".equals(conditionstring)) {
			    						if("startswith".equals(operator.toLowerCase())) {
			    							conditionstring=conditionstring + " LOWER("+field+") " + " LIKE '%"+value.toLowerCase()+"%'";
			    						}
			    						if("eq".equals(operator.toLowerCase())) {
			    							conditionstring=conditionstring + " LOWER("+field+") " + " = '"+value.toLowerCase()+"'";
			    						}
			    						
			    					}
			    					else {
			    						if("startswith".equals(operator.toLowerCase())) {
			    							conditionstring=conditionstring + " AND " + " LOWER("+field+") " + " LIKE '%"+value.toLowerCase()+"%' ";
			    						}
			    						if("eq".equals(operator.toLowerCase())) {
			    							conditionstring=conditionstring + " AND " + " LOWER("+field+") " + " = '"+value.toLowerCase()+"'";
			    						}
			    					}
			    				}
			    			}
			    			if(!conditionstring.equals("WHERE")) {
			    				mainQueryString=mainQueryString+conditionstring;
			    				
			    				if(conditionString!=null) {
			    					mainQueryString=mainQueryString+" AND  " +conditionString;
			    				}
			    			}
			    		}
			    	}
		    	}
		    	
		    }
		    if(limitstring!=null) {
		    	mainQueryString=mainQueryString+" " +limitstring;
		    }
		    
		    System.out.println("<=======>");
		    System.out.println(mainQueryString);
		    System.out.println("<=======>");
		    
		    if (queryparameters!=null) {
		    	l = jdbctemplate.queryForList(mainQueryString,queryparameters);
		    }
		    else {
		    	l=jdbctemplate.queryForList(mainQueryString);
		    }
		    int total = jdbctemplate.queryForObject(
				    countQueryString, Integer.class);
		    
		    result.setTotal(total);
			result.setData(l);
			return result;
		}
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	// getTotal km for single vehicle created 2018-11-02 
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public double getTotalKm(String d,String v,String f) {
		try {
			//System.out.println("------------ "+d+" "+v+" "+f);
			SimpleJdbcCall call = new SimpleJdbcCall(jdbctemplate)
					.withProcedureName("sp_km_single_veh")
	                .declareParameters(
	                        new SqlParameter("start_time", Types.VARCHAR),
	                        new SqlParameter("end_time", Types.VARCHAR),
							new SqlParameter("v_id", Types.BIGINT));
			
			MapSqlParameterSource paramMap = new MapSqlParameterSource()
	                .addValue("date_begin", d)
	                .addValue("date_end", f)
					.addValue("v_id",v);
			
			Map<String, Object> resultMap = call.execute(paramMap);
			
			List<LinkedCaseInsensitiveMap> vlist = (List)resultMap.get("#result-set-1");
			if(vlist.size()==1) {
				double total_km= Double.parseDouble(vlist.get(0).get("total_km").toString());
				if(total_km<0) total_km=0;
				return total_km;
			}
			else {
				System.out.println("procedure must return single row");
				return 0;
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
		
	}
	public List getListByNamedParam(String query , Map<String, List> param) {
		try {
			//System.out.println(query);
			NamedParameterJdbcTemplate template = 
				    new NamedParameterJdbcTemplate(jdbctemplate.getDataSource());
			List result = template.queryForList(query , param);
			
			return result;
			
		}
		catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public String getCurrentField(String query , Object[] params) {
		try {
			Object o = jdbctemplate.queryForObject(query
					,params,String.class);			
			
			return o.toString();
			
		}
		catch(Exception e) {
			System.err.println("aldaa uuslee ugudul oldsongui tiimees hooson utga butsaalaa");
			return "";
		}
	}
	
	public Object getSingleObjectById(String query ,Object[] params, String rowMapperClassPath) {
		try {
			Class mapperClass = classLoader.getClassByName(rowMapperClassPath);
			//System.out.println(query);
			Object result = jdbctemplate.queryForObject(query, params,new BeanPropertyRowMapper(mapperClass));
			return result;
		}
		catch(Exception e) {
			e.printStackTrace();
			System.err.println("an error occured when getting single object by id "+e.getMessage());
			return null;
		}
	}
	
    public Object getSingleObjectByMultiField(String query , Object[] params , String rowMapperClassPath) {
    	try {
    		Class mapperClass = classLoader.getClassByName(rowMapperClassPath);
			Object result = jdbctemplate.queryForObject(query, params ,new BeanPropertyRowMapper(mapperClass));
			return result;
    	}
    	catch(Exception e) {
    		System.err.println("an error occured when getting single object by multifield "+e.getMessage());
    		return null;
    	}
    }
    public Collection findAll(String query , Object[] params , String rowMapperClassPath) {
    	Class mapperClass = classLoader.getClassByName(rowMapperClassPath); 
        List resultList = jdbctemplate.query(query, params , 
        		new BeanPropertyRowMapper(mapperClass));
        return resultList;
    }
    
    
    public long insertObjectAndGetId (String insertQuery , Object[] params ) {
    	try {
    		jdbctemplate.update(insertQuery,params);
    		return jdbctemplate.queryForObject("select last_insert_id() " , Long.class);
    	}
    	catch(Exception e) {
    		System.out.println("an error occured when insert object to db "+e.getMessage());
    		return 0 ;
    	}
    }
    
    public boolean isUserExistWithCurrentEmail(String email) {
    	try {
    		String sql = "SELECT count(*) FROM banqtechcore_user WHERE username = ?";
    	    boolean result = false;
    	    int count = jdbctemplate.queryForObject(sql, new Object[] { email }, Integer.class);
    	    if (count > 0) {
    	      result = true;
    	    }
    	    return result;
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    		return false;
    	}
    }
	
}
