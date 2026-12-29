package com.HotelManage;

public class ThreadInterrupt {

    public static void main(String [] args){

        Thread t1=new Thread(()->{
            while(!Thread.currentThread().isInterrupted()){
                System.out.println("this is Interrupt class ");
            }
        });

        t1.start();
        try{
            Thread.sleep(5);
        }catch (InterruptedException e){}
        t1.interrupt();

    }
}
