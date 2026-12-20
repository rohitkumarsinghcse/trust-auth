package com.vistaworld.trustauth.helper;

import com.vistaworld.trustauth.config.properties.EmailConfig;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailHelper {

    private final JavaMailSender mailSender;
    private final EmailConfig config;

    @Async
    public void sendEmail(String[] to, String[] cc, String[] bcc, String subject, String textBody, String htmlBody) throws MessagingException {

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setFrom(config.getUsername());

        if (to != null && to.length > 0) {
            helper.setTo(to);
        }

        if (cc != null && cc.length > 0) {
            helper.setCc(cc);
        }

        if (bcc != null && bcc.length > 0) {
            helper.setBcc(bcc);
        }

        helper.setSubject(subject);

        if (htmlBody != null && !htmlBody.isBlank()) {
            helper.setText(textBody != null ? textBody : "", htmlBody);
        } else {
            helper.setText(textBody != null ? textBody : "", false);
        }

        mailSender.send(message);
    }
}
