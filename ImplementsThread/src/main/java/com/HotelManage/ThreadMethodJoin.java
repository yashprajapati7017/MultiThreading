package com.HotelManage;

public class ThreadMethodJoin {

    public static void main(String[] args) {

        System.out.println("the main thread is start ");

        Thread t1=new  Thread(()->{
            System.out.println(" this is thread t1 is start"+  Thread.currentThread().getName());
        });

        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){}

        Thread t2=new  Thread(()->{
            System.out.println(" this is thread t2 start"+  Thread.currentThread().getName());
        });

        try{
            Thread.sleep(2000);
        }
        catch(InterruptedException e){}



        try{
            t1.start();
            t1.sleep(3000);
        }
        catch (InterruptedException e){

        }

        try{
            t2.start();
            t2.join(3000);
        }catch(InterruptedException e){}

        System.out.println("the main thread is end ");

    }
}
