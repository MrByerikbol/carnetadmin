package com.banqtech;

public class Test {
	public static void main(String [] args) {
		
		int ekiSanHosindisi = new Test().addNumbers(5, 99);
		
		System.out.println("sizdin jauabiniz "+ekiSanHosindisi);
	}
	
	
	public int addNumbers(int a , int b) {
		return a*b;
	}
}
