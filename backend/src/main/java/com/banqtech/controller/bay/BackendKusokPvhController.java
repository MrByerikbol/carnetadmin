package com.banqtech.controller.bay;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.banqtech.dto.bay.PvhKusokDTO;
import com.banqtech.dto.bay.PvhKusokListDTO;
import com.banqtech.model.bay.PvhKusok;
import com.banqtech.service.bay.PvhKusokService;
import com.banqtech.service.core.BanqtechCoreService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
@RestController
@RequestMapping("/admin/order")
public class BackendKusokPvhController {
	@Autowired 
	BanqtechCoreService coreService;
	@Autowired
	PvhKusokService kusokService;
	private static Logger logger = LogManager.getLogger(BackendKusokPvhController.class);
	 /**
	  * kusok pvh zasah shineer uusgeh controller
	  * @param pvhKusokId tuhain kusokiin id hever 0 bol shine 0> bol zasah json avna 
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * @Return PvhKusokDTO 
	  * 
	  * */
	@RequestMapping(value="/newpvhkusok",method=RequestMethod.POST)
	public @ResponseBody PvhKusokDTO getDeliveryForm(@RequestBody String reqJSON) {
		 PvhKusokDTO pvhKusok=null;
		 try {
			 long id = new JSONObject(reqJSON).getLong("pvhKusokId");
			 if(id==0) {
				 pvhKusok = new PvhKusokDTO();
				 //sDelivery.setDeliveryShopId(String.valueOf(1));
			 }
			 else {
				 String hql = " from PvhKusok where kusokId=?0 ";
				 PvhKusok uPvhKusok = (PvhKusok)coreService.getCurrentById(hql,id);
				 pvhKusok = new PvhKusokDTO(uPvhKusok);
			 }
			 
			 return pvhKusok;
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("the pvh kusok problem  "+ e.getMessage());
			 
			 return pvhKusok;
		 }
		 
	}
	/**
	  * shine esvel zasagdsan kusokiin form json post hiih
	  * @param PvhKusokDTO 
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * 
	  * @Return 'success' gsen string bustsaana 
	  * 
	  * */
	@RequestMapping(value="/postpvhkusok",method=RequestMethod.POST)
	public @ResponseBody String postPvhKusokDTO(@RequestBody PvhKusokDTO pvhKusokDTO) {
		 
		 try {
			 
			 System.out.println("the request for pvhKusok "+new Gson().toJson(pvhKusokDTO));	
			 
			 kusokService.saveOrUpdateKusokPvh(pvhKusokDTO);
			 return "success";
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("an error occured when posting pvhKusok form  "+ e.getMessage());
			 
			 return "error";
		 }
		 
	}
	/**
	  * pvh kusok jagsaaltiig avah api
	  * @param bootstrap vue table ctx json 
	  
	  * @version 1.0
	  * @exception ymarch turliin exception barih ba shuud null butsaaj aldaag hevlene 
	  * 
	  * @Return PvhKusokListDTO 
	  * 
	  * */
	@RequestMapping(value="/pvhkusoklist",method=RequestMethod.POST)
	public @ResponseBody PvhKusokListDTO getKusokList(@RequestBody String ctx) {
		 
		 try {
			 
			 System.out.println("the request for pvhKusok " +ctx);
			 
			 return kusokService.getPvhKusokListDTO(ctx);
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("an error occured when posting pvhKusok form  "+ e.getMessage());
			 
			 return null;
		 }
		 
	}
	/**
	  * tuhain kusok Pvhgiin naagdaad uldsen pvh g oloh 
	  * @author Byerikbol
	  * 
	* */
	@RequestMapping(value="/getpvhkusokprem",method=RequestMethod.POST)
	public @ResponseBody int getPrematurePvh(@RequestBody String jsn) {
		 
		 try {
			 long detailId = new JSONObject(jsn).getLong("detailId");
			 System.out.println("the request for gettting premature pvh kusok  "+detailId);	
			 return kusokService.getPrematurePvh(detailId);
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("an error occured when posting pvhKusok form  "+ e.getMessage());
			 
			 return -1;
		 }
		 
	}
	/**
	  * tuhain kusokiig shuud duusgah controller
	  * @author Byerikbol
	  * 
	* */
	@RequestMapping(value="/completepvhkusok",method=RequestMethod.POST)
	public @ResponseBody String completePvhKusok(@RequestBody String jsn) {
		 
		 try {
			 long kusokId = new JSONObject(jsn).getLong("kusokId");
			 System.out.println("the request for completing the kusok  "+kusokId);	
			 
			 kusokService.completePvhKusok(kusokId);
			 
			 return "success";
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("an error occured when posting pvhKusok form  "+ e.getMessage());
			 
			 return "error";
		 }
		 
	}
	/**
	  * kusok pvh ustgah
	  * @param kusokId
	  * @author Byerikbol
	  * @return "success"
	  * ymar negen aldaa uusvel shuud "error" butsaana 
	* */
	@RequestMapping(value="/deletepvhkusok",method=RequestMethod.POST)
	public @ResponseBody String deletePvhKusok(@RequestBody String jsn) {
		 
		 try {
			 long kusokId = new JSONObject(jsn).getLong("kusokId");
			 System.out.println("the request for deleting   "+kusokId);	
			 String delQuery = "delete from bay_pvh_kusok where kusok_id = ?";
			 coreService.updateRecord(delQuery,new Object[] {kusokId});
			 return "success";
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("an error occured when posting pvhKusok form  "+ e.getMessage());
			 
			 return "error";
		 }
		 
	}
	/**
	  * kusok pvh ustgah
	  * @param kusokId
	  * @author Byerikbol
	  * @return "success"
	  * ymar negen aldaa uusvel shuud "error" butsaana 
	* */
	@RequestMapping(value="/setdonecount",method=RequestMethod.POST)
	public @ResponseBody String kusokDoneCount(@RequestBody String jsn) {
		 
		 try {
			 JSONObject obj = new JSONObject(jsn);
			 
			 long detailId = obj.getLong("detailId");
			 int doneCount = obj.getInt("doneCount");
			 
			 boolean doneResult = kusokService.setPvhKusokDoneCount(detailId, doneCount);
			 
			 if(doneResult) {
				 return "success";
			 }
			 else {
				 return "error";
			 }
			 
		 }
		 catch(Exception e) {
			 //e.printStackTrace();
			 logger.error("an error occured when posting pvhKusok form  "+ e.getMessage());
			 
			 return "error";
		 }
		 
	}
	
}
