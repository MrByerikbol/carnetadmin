package com.banqtech.model.core;
/**
 * Created by Byerikbol on 2/3/2019.
 */

import java.util.ArrayList;
import java.util.List;

public class MailObject {
    
	List<TaskCreatedMailObject> mails = new ArrayList<TaskCreatedMailObject>();

	public List<TaskCreatedMailObject> getMails() {
		return mails;
	}

	public void setMails(List<TaskCreatedMailObject> mails) {
		this.mails = mails;
	}
	
}
