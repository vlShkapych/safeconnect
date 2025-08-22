package com.vshk.safeconnect.utils;

public class EmailUtils {
   public static String getEmailMessage(String name,String host,String token){
       return String.format("Hello %s,\n\n your new account has been created. Click on link below to verify your account.\n\n %s \n\n The Support Team",name,getVerificationURL(host,token));
   }
    public static  String getResetPasswordMessage(String name,String host, String token){
        return String.format("Hello %s,\n\n Click on link below to reset your account.\n\n %s \n\n The Support Team",name,getVerificationURL(host,token));
    }
    public static String getVerificationURL(String host,String token){
       return String.format("%s/verify/account?token=%s", host, token);
    }

    public static String getResetPasswordURL(String host,String token){
        return String.format("%s/verify/account?token=%s", host, token);
    }
}
