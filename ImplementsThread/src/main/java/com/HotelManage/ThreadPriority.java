package com.HotelManage;

public class ThreadPriority {

    public static void main(String [] d){

        Thread t1= new Thread(()->{
            System.out.println("this is Thread 1 ");
        });

        Thread t2= new Thread(()->{
            System.out.println("this is Thread 2 ");
        });

        t1.setPriority(10);
        t1.start();
        t2.start();

    }

}
