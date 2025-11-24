package Pertemuan6;
class MyThread extends Thread {

    public void run() {
        System.out.println("Thread sedang berjalan: " + this.getName());
    }
}

public class ProgramThreads {
    public static void main(String[] args) {

        // Membuat beberapa thread
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t1.start();
        t2.start();
        t3.start();
    }
}

