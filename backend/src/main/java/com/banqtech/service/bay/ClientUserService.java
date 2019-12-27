package com.banqtech.service.bay;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.banqtech.service.core.BanqtechCoreService;

@Service
@Transactional
public class ClientUserService {
	@Autowired
	BanqtechCoreService coreService;
	private static Logger logger = LogManager.getLogger(ClientUserService.class);
	public boolean isUserPossible2Order(String userId) {
		try {
			String userCheckQuery  = "select count(*) from banqtechcore_user where id = ?";
			long userCheckCount = coreService.getCountingQueryResult(userCheckQuery, new Object[] {userId});
			if(userCheckCount==1) {
				return true;
			}
			return false;
		}
		catch(Exception e) {
			logger.error("client db d baigaa esehiin shalgah uyed aldaa garlaa");
			return false;
		}
	}
	
}
