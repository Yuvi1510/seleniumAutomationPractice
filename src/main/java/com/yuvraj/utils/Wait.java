package com.yuvraj.utils;

public class Wait {
    public static void waitForSeconds(double seconds){
        try{
            Thread.sleep((long) (seconds * 1000));
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}
