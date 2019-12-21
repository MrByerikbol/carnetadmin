package com.banqtech;

public class Main {
	private static final String SMTP_SERVER_HOST = "email-smtp.us-west-2.amazonaws.com";
    private static final String SMTP_SERVER_PORT = "587";
    private static final String SUBJECT = "Sending mail with SES SMTP and Java Mail";
    private static final String BODY = "Hi,<br><br>This is a programmatic email.";

    public static void main(String[] args) {
    	
    	
        final String SMTP_USER_NAME = "AKIAJBS63IOBRI4DIX2A";
        final String SMTP_USER_PASSWORD = "BHs20x0BC8aGGvX52xeAhBhPHH8qwp+pSUJ/8CCPIZ63";
        final String FROM_USER_EMAIL = "notifications@teever.mn";
        final String FROM_USER_FULLNAME = "berikbol";
        final String TO_USER_EMAIL = "berikboltt@gmail.com";

        SendingMailThroughAWSSESSMTPServer sendingMailThroughAWSSESSMTPServer = new SendingMailThroughAWSSESSMTPServer();
        sendingMailThroughAWSSESSMTPServer.sendMail(SMTP_SERVER_HOST, SMTP_SERVER_PORT, SMTP_USER_NAME, SMTP_USER_PASSWORD, FROM_USER_EMAIL, FROM_USER_FULLNAME, TO_USER_EMAIL, SUBJECT, BODY);
    }
}
