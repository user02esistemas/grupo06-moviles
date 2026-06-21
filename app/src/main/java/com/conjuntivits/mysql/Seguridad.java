package com.conjuntivits.mysql;

import java.security.MessageDigest;

public class Seguridad {
    public static String hashearContr(String password){
        try{
            MessageDigest hash = MessageDigest.getInstance("SHA-256");
            byte[] contraHash = hash.digest(password.getBytes("UTF-8"));

            StringBuilder hexString = new StringBuilder();
            for(byte b: contraHash){
                String hex = Integer.toHexString(0xff & b);
                if(hex.length() == 1){
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error al hashear la contraseña", e);
        }
    }
}
