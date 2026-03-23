package com.yuvraj.utils;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

import java.io.File;
import java.nio.file.Path;
import java.util.Properties;

public class EmailSender {
    public static void main(String[] args) {
        final String sender = "emailsendingtest1029@gmail.com";
        final String appPassword="istrjbeehvqqgdil";
        final String receiver = "yuvrajpun544@gmail.com";

        //SMTP server properties
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.host","smtp.gmail.com");
        properties.put("mail.smtp.starttls.enable","true");
        properties.put("mail.smtp.port","587");


        Session session =  Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(sender, appPassword);
            }
        });

        session.setDebug(true);

//        System.out.println(Path.of("").toAbsolutePath());

        try{
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(sender));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(receiver));
            message.setSubject("Test Email from Java with attach");
//            message.setText("Hello world!\nThis is a test mail.");

            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText("Email test with attachment");

            MimeBodyPart attachmentPart = new MimeBodyPart();
            String filePath = Path.of("").toAbsolutePath()+"/reports/html/report.html";
            attachmentPart.attachFile(new File(filePath));

            MimeMultipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            multipart.addBodyPart(attachmentPart);
            message.setContent(multipart);

            Transport.send(message);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
