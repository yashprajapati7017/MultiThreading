package com.HotelManage;

public class CurrentThread {

    public static void main(String[] args) {

        Thread t1=new Thread(()->{
            System.out.println(Thread.currentThread().getName());
        });

        Thread t2=new Thread(()->{
            System.out.println(Thread.currentThread().getName());
        });

        t1.setName("Worker01");
        t2.setName("Worker02");

        t1.start();
        t2.start();

    }

}
