package com.HotelManage;

public class RaceCondition {

    public static void main(String[] args) {

        Count c=new Count();

        Thread t1=new Thread(()->{
            for(int i=0;i<1000;i++){
                c.Increment();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=0;i<1000;i++){
                c.Increment();
            }
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch(InterruptedException e){}

        System.out.println(c.count);

    }
}

class Count{

    int count=0;

    public void Increment(){
        count++;
    }
}