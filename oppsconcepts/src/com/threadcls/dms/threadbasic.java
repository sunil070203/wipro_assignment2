package com.threadcls.dms;	



//IF RUNNABLE AND THREAD IS EXTENDED, THE METHOD CAN BE RUN IF WE CALLED IT WRONG 


//class Threadss extends Thread{
//	public void run1() {
//		System.out.println("Thread is extended and compiled x");
//	}
//	public void run2() {
//		System.out.println("Thread is extended and compiled");
//	}
//}


import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
 
public class Executor_Thread {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExecutorService es=Executors.newFixedThreadPool(5);
		es.submit(()-> System.out.println("task1"));
		es.submit(()-> System.out.println("task2"));
		es.submit(()-> System.out.println("task3"));
		es.submit(()-> System.out.println("task4"));
		es.submit(()-> System.out.println("task5"));
		es.shutdown();
	}
 
}
 
 

class MyRunnable implements Runnable{
	public void run() {
		System.out.println("Runnable is running ");
	}
}
public class threadbasic {
	public static void main(String[] args) {
		Thread t = new Thread(new MyRunnable());
		t.start();
	}
}
