package com.codingshuttle.urlShorter.utils;


public final class Base62Encoder {
    private static final String BASE62="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private Base62Encoder(){}

    public static String encoder(long value){
        if(value == 0){
            return String.valueOf(BASE62.charAt(0));
        }

        StringBuilder sb=new StringBuilder();
        while(value > 0){
            int rem = (int) (value%62);
            sb.append(BASE62.charAt(rem));
            value/=62;
        }

        return sb.reverse().toString();
    }
}
