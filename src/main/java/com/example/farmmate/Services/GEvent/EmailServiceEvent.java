package com.example.farmmate.Services.GEvent;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.InputStreamSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceEvent {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmailWithPdf(String to, String subject, String body, byte[] pdfContent, String pdfFilename) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();

        MimeMessageHelper helper = new MimeMessageHelper(message, true); // true = multipart
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(body, true); // true = HTML

        InputStreamSource attachment = new ByteArrayResource(pdfContent);
        helper.addAttachment(pdfFilename, attachment);

        mailSender.send(message);
    }
}

