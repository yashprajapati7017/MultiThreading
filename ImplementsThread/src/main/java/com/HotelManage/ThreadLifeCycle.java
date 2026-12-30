package com.HotelManage;

public class ThreadLifeCycle {
    public static void main(String[] args){
        Thread MainThreas=Thread.currentThread();

        Thread t1 = new Thread( ()->{
            System.out.println("This is Thread life cycle");
            System.out.println("MainThreads Status"+MainThreas.getState());
        });

        System.out.println(t1.getState());

        t1.start();
        System.out.println(t1.getState());
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println(t1.getState());
        }

        System.out.println(t1.getState());
    }
}
