package com.banqtech;

public class MyThread extends Thread{
	public void run() {
		System.out.println("this is the thread");
	}
	public static void main(String[] args) {
		MyThread obj = new MyThread();
		obj.start();
	}
}
