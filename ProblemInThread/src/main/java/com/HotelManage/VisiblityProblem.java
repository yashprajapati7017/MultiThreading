package com.HotelManage;

public class VisiblityProblem {

    static volatile boolean flag=false;     // volatile is solution of Visiblity

    public static void main(String[] args) {

        Thread t1=new Thread(()->{
            try {
                Thread.sleep(5);
            }catch (InterruptedException e){}
            flag=true;
        });

        Thread t2=new Thread(()->{
            while(!flag){
                System.out.println("running ... ");
            }
            System.out.println("Thread 2 is complete");
        });

        t1.start();
        t2.start();

    }

}
