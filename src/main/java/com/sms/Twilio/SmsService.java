package com.sms.Twilio;

import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SmsService {

    private final TwilioConfig twilioConfig;

    public String sendSms(String to, String message) {
        try {
            Message msg = Message.creator(
                    new PhoneNumber(to.trim().replaceAll("\\s", "")),
                    new PhoneNumber(twilioConfig.getPhoneNumber()),
                    message
            ).create();

            log.info("Sending SMS to {}", to);

            return msg.getSid();

        } catch (ApiException e) {
            log.error("Twilio failed: {}", e.getMessage());
            throw new RuntimeException("Twilio error: " + e.getMessage());
        }
    }
}