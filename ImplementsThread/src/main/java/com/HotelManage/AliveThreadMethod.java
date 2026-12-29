package com.HotelManage;

public class AliveThreadMethod {
    public static void main(String []args){

        Thread t1=new Thread(()->{
            System.out.println(" this is thread t1 start"+  Thread.currentThread().getName());
        });

        System.out.println(t1.isAlive());
        t1.start();
        System.out.println(t1.isAlive());

        try{
            Thread.sleep(3000);
        }catch(InterruptedException e){}

        System.out.println(t1.isAlive());
    }
}
