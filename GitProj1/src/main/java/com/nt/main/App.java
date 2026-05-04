package com.nt.main;


public class App {
	
	
	public int Sum(int a,int b) {
		return a+b;
	}
	public int substraction(int a ,int b) {
		return a-b;
	}
	public static void main(String[] args) {
       App app = new App();
      System.out.println("The Sum is :"+ app.Sum(10, 20));
      System.out.println("The Sum is :"+ app.substraction(10, 20));
      
    }
}
