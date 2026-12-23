package com.trainreservation.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service
public class WhatsAppService {

    @Value("${twilio.account-sid:}")
    private String ACCOUNT_SID;
    @Value("${twilio.auth-token:}")
    private String AUTH_TOKEN;
    @Value("${twilio.from-whatsapp:}")
    private String FROM_WHATSAPP;

    public void sendWhatsApp(String phoneNumber, String messageBody) {
        if (ACCOUNT_SID.isBlank() || AUTH_TOKEN.isBlank() || FROM_WHATSAPP.isBlank()) {
            return; // Optional external notifications for the local demo.
        }
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        Message.creator(
                new com.twilio.type.PhoneNumber("whatsapp:" + formatPhone(phoneNumber)),
                new com.twilio.type.PhoneNumber(FROM_WHATSAPP),
                messageBody
        ).create();
    }

    private String formatPhone(String phone) {
        phone = phone.replace(" ", "");

        if (phone.startsWith("0")) {
            return "+212" + phone.substring(1);
        }

        if (!phone.startsWith("+")) {
            return "+" + phone;
        }

        return phone;
    }
}