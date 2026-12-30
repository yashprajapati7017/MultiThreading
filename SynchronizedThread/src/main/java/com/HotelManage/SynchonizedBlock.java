package com.HotelManage;

public class SynchonizedBlock {

    public static void main(String[] args){

        Count01 count01 = new Count01();

        Thread t1=new Thread(()->{
            for(int i=0;i<10000;i++){
                count01.Increment();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=0;i<10000;i++){
                count01.Increment();
            }
        });
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }catch(InterruptedException e){}

        System.out.println(count01.count);

    }

}

class Count01{

    public int count;

    public void Increment(){

        synchronized (this){
            count++;
        }

    }


}
