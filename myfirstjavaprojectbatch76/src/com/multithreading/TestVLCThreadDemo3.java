package com.multithreading;

class VideoThread extends Thread {

	@Override
	public void run() {

		for (int i = 0; i <= 10; i++) {
			System.out.println("Video : " + i);
		}

	}

}

class AudioThread extends Thread {

	@Override
	public void run() {
		for (int i = 0; i <= 10; i++) {
			System.out.println("Audio : " + i);
		}
	}

}

class TimerThread extends Thread {

	@Override
	public void run() {

		for (int i = 0; i <= 10; i++) {
			System.out.println("Timer : " + i);
		}

	}

}

public class TestVLCThreadDemo3 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		VideoThread vt = new VideoThread();
		AudioThread at = new AudioThread();
		TimerThread tt = new TimerThread();

		vt.start();
		at.start();
		tt.start();
		
		System.out.println("main method ended ");
	}

}
