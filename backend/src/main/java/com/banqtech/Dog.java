package com.banqtech;

public class Dog {
	private final String nick;
	public static void main(String[] args) {
		 
	}
	Dog(String name){
		this.nick=name;
		// this is it
	}
	public String name () {
		return this.nick;
	}
	
	public Dog rename(String newName) {

		return new Dog(newName);
	}
	
	
	
}
