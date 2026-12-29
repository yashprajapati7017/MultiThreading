package com.HotelManage;

public class ThreadMethodYield {
    public static void main(String[] args) {

        Thread t1=new Thread(()->{
            for(int i=0;i<=10;i++){
                System.out.println("the thread t1 is running : "+i);
                Thread.yield();
            }
        });

        Thread t2 = new Thread(()->{
           for(int i=0;i<10;i++){
               System.out.println("the thread t2 is running : "+i);
           }
        });

        t1.start();
        t2.start();

    }
}
