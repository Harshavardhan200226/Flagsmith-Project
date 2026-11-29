package com.busticketbooking.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired private JavaMailSender mailSender;

    @Async
    public void sendBookingEmail(String to, String name, String status) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Bus Ticket Status: " + status);
        message.setText("Hello " + name + ",\nYour booking is now " + status);
        mailSender.send(message);
    }
}
