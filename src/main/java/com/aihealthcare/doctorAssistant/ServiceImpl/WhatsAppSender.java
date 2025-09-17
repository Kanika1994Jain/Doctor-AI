package com.aihealthcare.doctorAssistant.ServiceImpl;

import org.springframework.stereotype.Service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

@Service
public class WhatsAppSender {
    public static final String ACCOUNT_SID = "AC30090bf3d2293a096e8cd58463055212";
    public static final String AUTH_TOKEN = "a5fc8458fbf6ed35562832c02a44eca8";
    
 // Twilio Sandbox WhatsApp number (or your Twilio WhatsApp sender number)
    private static final String FROM_WHATSAPP_NUMBER = "whatsapp:+14155238886";

    // Cardiologist's WhatsApp number, format with country code, e.g., whatsapp:+1234567890
    private static final String CARDIOLOGIST_WHATSAPP_NUMBER = "whatsapp:+919999193645";


    public static void sendWhatsAppMessage(String messageBody) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
        Message message = Message.creator(
            new PhoneNumber(CARDIOLOGIST_WHATSAPP_NUMBER ),
            new PhoneNumber("whatsapp:+14155238886"), // Twilio Sandbox Number
            messageBody
        ).create();

        System.out.println("WhatsApp message sent: " + message.getSid());
    }
}
