package com.myproject.api.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class WelcomeMailService {
    private final JavaMailSender mailSender;
    @Value("${app.mail.from:no-reply@myproject.local}")
    private String fromEmail;

    public WelcomeMailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendWelcomeMail(String toEmail, String username) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setFrom(fromEmail);
        msg.setTo(toEmail);
        msg.setSubject("Welcome to THE HILL!");
        msg.setText("Welcome to THE HILL!\n\nCongratulations, your customer account has been successfully activated. For your next purchase, please log in to enjoy a more convenient checkout experience.\n\nThank you for joining us!");
        mailSender.send(msg);
    }
}
