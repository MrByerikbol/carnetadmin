package com.banqtech;
class Other{
	public Other() {
		System.out.println();
		
		while(true) {
			System.out.println("something wrong with it main value hs");
		}
	}
}
class Q {
	int num ;
	boolean setValue = false;
	public Q() {}
	public synchronized void put(int num) {
		while(setValue) {
			
			try{wait();}catch(Exception e) {}
		}
		System.out.println("put: "+num);
		this.num=num;
		
		setValue=true;
		notify();
	}
	public synchronized void get () {
		while(!setValue) {
			try{wait();}catch(Exception e) {}
		}
		System.out.println("get: "+num);
		setValue=false;
		
		notify();
	}
	
}
class Producer implements Runnable{
	Q o ;
	public Producer(Q q) {
		this.o=q;
		Thread thread = new Thread(this,"producer");
		thread.start();
	}
	@Override
	public void run() {
		
		int num=0;
		while(true) {
			
			o.put(num);
			try {Thread.sleep(1000);}catch(Exception e) {}
			num++;
		}
	}
}
class Consumer implements Runnable{
	Q o ;
	public Consumer(Q q) {
		this.o=q;
		Thread thread = new Thread(this,"consumer");
		thread.start();
	}
	@Override
	public void run() {
		
		
		while(true) {
			
			o.get();
			try {Thread.sleep(2000);}catch(Exception e) {}
		
		}
	}
}
public class EntireThread {
	
	
	public static void main(String[] args) {
		System.out.println("app started");
		Q q = new Q();
		new Producer(q);
		new Consumer(q);
		System.out.println("app finished");
	}
}
