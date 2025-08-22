package com.vshk.safeconnect.domain;

public class RequestContext {
    private static final ThreadLocal<Long> USER_ID = new ThreadLocal<Long>();

    public RequestContext(){}

    static public void start(){
        USER_ID.remove();
    }
    public static Long getUserId(){
        return USER_ID.get();
    }
    public static void setUserId(Long userId){
        USER_ID.set(userId);
    }
}
