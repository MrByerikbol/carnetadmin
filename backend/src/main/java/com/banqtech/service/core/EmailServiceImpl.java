package com.banqtech.service.core;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.stereotype.Service;

/**
 * Created by Byerikbol on 2/3/2019.
 */

@Service
public class EmailServiceImpl implements EmailService {
	static final String FROM = "notifications@teever.mn";
	static final String FROMNAME = "www.teever.mn";
	static final String SMTP_USERNAME = "AKIAJBS63IOBRI4DIX2A";
	static final String SMTP_PASSWORD = "BHs20x0BC8aGGvX52xeAhBhPHH8qwp+pSUJ/8CCPIZ63";
	static final String HOST = "email-smtp.us-west-2.amazonaws.com";
	static final String CONFIGSET = "ConfigSet";
	static final int PORT = 587;
    /*static final String FROM = "notifications@teever.mn";
    static final String FROMNAME = "www.teever.mn";
    static final String SMTP_USERNAME = "berikboltt@gmail.com";
    static final String SMTP_PASSWORD = "@2019Byerikbol";
    static final String HOST = "smtp.gmail.com";
    static final String CONFIGSET = "ConfigSet";
    static final int PORT = 587;*/
   

    public boolean sendSimpleMessage(String to, String subject, String body) {
        try {
        	
        	System.out.println("mail will be sent to "+to);
        	
        	Properties props = System.getProperties();
        	props.put("mail.transport.protocol", "smtp");
        	props.put("mail.smtp.port", PORT); 
        	props.put("mail.smtp.starttls.enable", "true");
        	props.put("mail.smtp.auth", "true");
        	//this line is so important
        	props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        	props.put("mail.smtp.timeout",50000);
        	
        	/*Session session = Session.getDefaultInstance(props,
                    new javax.mail.Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(SMTP_USERNAME, SMTP_PASSWORD);
                }
            });*/
        	Session session = Session.getDefaultInstance(props);
            MimeMessage msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(FROM,FROMNAME));
            msg.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            msg.setSubject(subject);
            msg.setContent(body,"text/html;charset=UTF-8");
            msg.setHeader("X-SES-CONFIGURATION-SET", CONFIGSET);
            Transport transport = session.getTransport();
            try{
                System.out.println("Sending...");
                transport.connect(HOST, SMTP_USERNAME, SMTP_PASSWORD);
                transport.sendMessage(msg, msg.getAllRecipients());
                
                //Transport trans = session.getTransport("smtp");
                //trans.send(msg);
                //Transport.send(msg);
                
                System.out.println("Email sent!");
            }
            catch (Exception ex) {
                System.out.println("The email was not sent.");
                System.out.println("Error message: " + ex.getMessage());
                //ex.printStackTrace();
                return false;
            }
            finally{
            	transport.close();
            }
            
            return true ;
            
        } 
        catch (Exception exception) {
        	//exception.printStackTrace();
            return false;
        }
    }
    
    
    
//    @Override
//    public void sendMessageWithAttachment(String to,
//                                          String subject,
//                                          String text,
//                                          String pathToAttachment) {
//        try {
//            MimeMessage message = emailSender.createMimeMessage();
//            // pass 'true' to the constructor to create a multipart message
//            MimeMessageHelper helper = new MimeMessageHelper(message, true);
//
//            helper.setTo(to);
//            helper.setSubject(subject);
//            helper.setText(text);
//
//            FileSystemResource file = new FileSystemResource(new File(pathToAttachment));
//            helper.addAttachment("Invoice", file);
//
//            emailSender.send(message);
//        } catch (MessagingException e) {
//            e.printStackTrace();
//        }
//    }
}