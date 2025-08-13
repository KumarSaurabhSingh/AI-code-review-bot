package com.saurabh.aibot.util;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.Formatter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HmacVerifier {

    @Value("${github.webhook.secret}")
    private String webhookSecret;

    public boolean isValidSignature(String signature, String payload) {
        try {
            String expected = "sha256=" + hmacSha256(payload, webhookSecret);
            return expected.equals(signature);
        } catch (Exception e) {
            return false;
        }
    }

    private String hmacSha256(String data, String key) throws Exception {
        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "HmacSHA256");
        sha256_HMAC.init(secretKey);
        return byteToHex(sha256_HMAC.doFinal(data.getBytes()));
    }

    private String byteToHex(final byte[] bytes) {
        Formatter formatter = new Formatter();
        for (byte b : bytes) {
            formatter.format("%02x", b);
        }
        return formatter.toString();
    }
}
