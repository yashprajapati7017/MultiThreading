package com.HotelManage;

public class SynchronizedMethodLock {

    public static void main(String[] args){

        Demo demo=new Demo();

        Thread t1 = new Thread(()->{
            demo.m1();
        });

        Thread t2 = new Thread(()->{
            demo.m2();
        });

        t1.start();
        t2.start();
    }

}

class Demo{

    synchronized public void m1(){
        System.out.println( Thread.currentThread().getName() +"is enter in m1");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {}

        System.out.println( Thread.currentThread().getName() +"is exit in m1");
    }
    synchronized public void m2(){
        System.out.println( Thread.currentThread().getName() +"m2");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {}
        System.out.println( Thread.currentThread().getName() +"m2 is exit in m2");
    }

}