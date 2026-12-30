package com.HotelManage;

public class Main {
    public static void main(String[] args) {

        Count c=new Count();

        Thread t1=new Thread(()->{
            for(int i=0;i<10000;i++){
                c.Increament();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=0;i<10000;i++){
                c.Increament();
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
    public int count=0;
    public synchronized void Increament(){
        count++;
    }
}