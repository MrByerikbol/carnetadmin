package com.banqtech.service.core;

public interface EmailService {
	 boolean sendSimpleMessage(String to,
             String subject,
             String text);
//	 //boolean sendMessageWithAttachment(String to,
//                     String subject,
//                     String text,
//                     String pathToAttachment);
}
