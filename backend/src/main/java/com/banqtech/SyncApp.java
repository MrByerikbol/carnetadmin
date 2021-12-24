package com.banqtech;
class Printer {
	public void printDoucment(int numberOfDocs , String documentName) {
		for(int i = 1;i<=numberOfDocs;i++)
		System.out.println(">> "+1+" " +documentName);
	}
}
class MyThread1 extends Thread{
	Printer printer ;
	public MyThread1(Printer printer) {
		this.printer=printer;
	}
	
	@Override
	public void run() {
		printer.printDoucment(10, "BerikbolDocument.pdf");
	}
}

public class SyncApp {
	public static void main (String[] args) {
		System.out.println("==Application Started==");
		MyThread1 thread = new MyThread1(new Printer());
		thread.start();
		System.out.println("==Application Executed==");
	}
}
