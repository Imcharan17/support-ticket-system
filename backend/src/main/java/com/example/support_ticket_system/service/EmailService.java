package com.example.support_ticket_system.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // ✅ Send OTP for registration or password reset
    public String sendOtpEmail(String toEmail) {
        String otp = String.format("%06d", new Random().nextInt(999999)); // 6-digit OTP
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject("Your OTP Code - Support Ticket System");
            message.setText("Dear User,\n\nYour One-Time Password (OTP) is: " + otp
                    + "\n\nThis OTP is valid for 5 minutes only.\n\nIf you didn’t request this, please ignore.\n\nBest Regards,\nTeam Support Ticket System");

            mailSender.send(message);
            System.out.println("✅ OTP email sent successfully to " + toEmail);
        } catch (Exception e) {
            System.out.println("❌ Error while sending OTP email: " + e.getMessage());
            e.printStackTrace();
        }
        return otp;
    }

    // ✅ Send reset password OTP email (if you want a separate design)
    public String sendResetOtpEmail(String toEmail) {
        String otp = String.format("%06d", new Random().nextInt(999999)); // Generate OTP
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setSubject("Password Reset OTP - Support Ticket System");
            message.setText("Hi,\n\nWe received a request to reset your password.\n"
                    + "Your OTP for password reset is: " + otp
                    + "\n\nThis OTP is valid for 5 minutes only.\n"
                    + "If you didn’t request this, please ignore this message.\n\n"
                    + "Best Regards,\nTeam Support Ticket System");

            mailSender.send(message);
            System.out.println("✅ Reset password OTP sent to " + toEmail);
        } catch (Exception e) {
            System.out.println("❌ Error while sending reset OTP email: " + e.getMessage());
            e.printStackTrace();
        }
        return otp;
    }

}
