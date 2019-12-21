package com.banqtech;

public class Learning implements Runnable{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("the new thread will start");
	}
	public static void main(String [] args) {
		Thread thread= new Thread(new Learning());
		
		thread.start();
	}
	
}
