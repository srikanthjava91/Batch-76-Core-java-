package com.multithreading.producerconsumerproblem;

class Resource {

	int i;
	boolean status = false;

	public synchronized void put(int i) throws InterruptedException {
		while (status) {
			wait();
		}

		this.i = i;
		System.out.println("PUT :" + i);
		status = true;
		notify();
	}

	public synchronized void get() throws InterruptedException {

		while (!status) {
			wait();
		}
		System.out.println("GET : " + i);
		status = false;
		notify();
	}

}

class Producer implements Runnable {

	Resource r;

	Producer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Producer");
		t.start();
	}

	@Override
	public void run() {

		int i = 0;
		while (true) {

			try {
				Thread.sleep(1000);
				r.put(i++);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

class Consumer implements Runnable {
	Resource r;

	Consumer(Resource r) {
		this.r = r;
		Thread t = new Thread(this, "Consumer");
		t.start();
	}

	@Override
	public void run() {

		while (true) {

			try {
				Thread.sleep(1000);
				r.get();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class InterCommunicationThreadDemo {

	public static void main(String[] args) {
		Resource r = new Resource();
		Producer p1 = new Producer(r);
		Consumer c1 = new Consumer(r);

	}

}
