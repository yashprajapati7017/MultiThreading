package com.HotelManage;

public class Thread01 {
    public static void main(String[] args) {
        Thread t1=new Thread(()->{
            System.out.println("Hello this is Thread01 \n"+Thread.currentThread().getName());
        });
        Thread02 thread02=new Thread02();
        Thread t2=new Thread(thread02);
        t1.start();
        t2.start();
    }
}

class Thread02 implements Runnable{
    @Override
    public void run() {
        System.out.println("Hello this is Thread02 \n"+Thread.currentThread().getName());
    }
}