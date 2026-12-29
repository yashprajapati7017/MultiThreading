package com.HotelManage;

public class ThreadMethodSleep {

    public static void main(String[] args) {

        Thread t1=new Thread(()->{
            System.out.println("this is thread t1"+Thread.currentThread().getName());
        });
        Thread t2=new Thread(()->{
            System.out.println("this is thread t2"+Thread.currentThread().getName());
        });
        t1.start();
        try{
            t1.sleep(2000);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        t2.start();

    }

}