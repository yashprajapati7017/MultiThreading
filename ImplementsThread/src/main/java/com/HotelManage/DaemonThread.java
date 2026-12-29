package com.HotelManage;

public class DaemonThread {

    public static void main(String[] args) {

        Thread t1 =new  Thread(()->{
            while(true){
                System.out.println("Running .... ");
            }
        });

        t1.setDaemon(true);
        t1.start();

        try{
            Thread.sleep(05);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

    }

}
