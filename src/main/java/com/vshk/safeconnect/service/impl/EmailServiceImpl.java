package com.vshk.safeconnect.service.impl;

import com.vshk.safeconnect.exception.ApiException;
import com.vshk.safeconnect.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import static com.vshk.safeconnect.utils.EmailUtils.getEmailMessage;
import static com.vshk.safeconnect.utils.EmailUtils.getResetPasswordMessage;


@Slf4j
@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {
    public static final String NEW_USER_ACCOUNT_VERIFICATION = "New user account verification";
    public static final String PASSWORD_RESET_REQUEST = "Reset password request";
    private final JavaMailSender sender;

    @Value("${spring.mail.verify.host}")
    private String host;
    @Value("${spring.mail.username}")
    private String fromEmail;

    @Override
    @Async
    public void sendNewAccountEmail(String name, String email, String token) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setSubject(NEW_USER_ACCOUNT_VERIFICATION);
            message.setFrom(fromEmail);
            message.setTo(email);
            message.setText(getEmailMessage(name,host,token));
            sender.send(message);

        }catch (Exception exception){
           log.error(exception.getLocalizedMessage());
            throw new ApiException("Unable to send message");
        }

    }

    @Override
    @Async
    public void sendPasswordResetEmail(String name, String email, String token) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setSubject(PASSWORD_RESET_REQUEST);
            message.setFrom(fromEmail);
            message.setTo(email);
            message.setText(getResetPasswordMessage(name,host,token));
            sender.send(message);

        }catch (Exception exception){
            log.error(exception.getLocalizedMessage());
            throw new ApiException("Unable to send message");
        }
    }
}
