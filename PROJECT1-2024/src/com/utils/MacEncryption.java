package com.utils;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.security.*;
import com.Dao.Test;

public class MacEncryption {
	 public static String getMacenc(String message,String secretKey) throws Exception {
	        

	        // Choose the MAC algorithm (HMAC-SHA256 in this case)
	        Mac hmacSha256 = Mac.getInstance("HmacSHA256");

	        // Generate secret key 
	        SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey.getBytes(), "HmacSHA256");
	        hmacSha256.init(secretKeySpec);

	        // Compute the MAC
	        byte[] macBytes = hmacSha256.doFinal(message.getBytes());

	        // Print the MAC as a hexadecimal string
	        StringBuilder sb = new StringBuilder();
	        for (byte b : macBytes) {
	            sb.append(String.format("%02x", b));
	        }
	        String macHex = sb.toString();

	        System.out.println("Message: " + message);
	        System.out.println("MAC (HMAC-SHA256): " + macHex);
			return macHex;
	    }
	}


