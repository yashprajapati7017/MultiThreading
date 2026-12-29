package com.HotelManage;

public class Main {
    public static void main(String[] args) {

        my T1=new my();
        T1.start();
    }
}

class my extends Thread{
    @Override
    public void run() {
        System.out.println("Hello this thread class");
    }
}
