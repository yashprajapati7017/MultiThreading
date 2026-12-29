package com.HotelManage;

public class Thread03 {
    public static void main(String[] args) {

        Thread th1=new Thread(()->{
            for(int i=0;i<=20;i++){
                if(i%2==0){
                    System.out.println("T1 : "+i);
                }
            }
        });

        Thread th2=new Thread(()->{
            for(int i=0;i<=20;i++){
                if(i%2!=0){
                    System.out.println("T2 : "+i);
                }
            }
        });
        th1.start();
        th2.start();
    }
}
