package com.utils;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

public class MacwithXOROperation {
	 public static void main(String[] args) throws NoSuchAlgorithmException {
	        // Key for MAC encryption
	        byte[] key = "my_secret_key".getBytes();

	        // Message to be encrypted
	        byte[] message = "Hello, World!".getBytes();

	        // Calculate the MAC using XOR operation
	        byte[] mac = calculateMac(key, message);

	        // Print the MAC
	        System.out.println("MAC: " + bytesToHex(mac));

	        // Verify the MAC
	        boolean isValid = verifyMac(key, message, mac);
	        System.out.println("MAC is valid: " + isValid);
	    }

	    public static byte[] calculateMac(byte[] key, byte[] message) {
	        byte[] mac = new byte[key.length];
	        for (int i = 0; i < key.length; i++) {
	            mac[i] = (byte) (key[i] ^ message[i % message.length]);
	        }
	        return mac;
	    }

	    public static boolean verifyMac(byte[] key, byte[] message, byte[] mac) {
	        byte[] calculatedMac = calculateMac(key, message);
	        return Arrays.equals(calculatedMac, mac);
	    }

	    public static String bytesToHex(byte[] bytes) {
	        StringBuilder hexString = new StringBuilder();
	        for (byte b : bytes) {
	            String hex = Integer.toHexString(b & 0xFF);
	            if (hex.length() == 1) {
	                hexString.append("0");
	            }
	            hexString.append(hex);
	        }
	        return hexString.toString();
	    }
	}


