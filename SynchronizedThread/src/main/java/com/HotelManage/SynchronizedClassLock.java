package com.HotelManage;

public class SynchronizedClassLock {

    public static void main(String[] args) {

        Thread t1=new Thread(()->{
            ClassLock.Count();
        });
        Thread t2=new Thread(()->{
            ClassLock.Count();
        });
        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}

class ClassLock{

    static int count=0;

    static synchronized void Count(){

        try{
            Thread.sleep(2000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        count++;
        System.out.println(count);
    }

}