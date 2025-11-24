package Pertemuan6;
public class BanyakThreads {

    public static void main(String[] args) {
        int jumlahThread = 10; 

        for (int i = 1; i <= jumlahThread; i++) {
            Thread t = new Thread(new Pekerjaan(i));
            t.start();
        }
    }
}
class Pekerjaan implements Runnable {

    private int nomor;

    public Pekerjaan(int nomor) {
        this.nomor = nomor;
    }

    @Override
    public void run() {
        System.out.println("Thread ke-" + nomor + " sedang berjalan...");
    }
}
