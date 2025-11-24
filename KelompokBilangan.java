package Pertemuan6;
import java.util.Scanner;
public class KelompokBilangan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int total = 0;
        int jumlah = 0;

        System.out.println("Masukkan angka, ketik 0 untuk berhenti:");

        while (true) {
            int x = sc.nextInt();
            if (x == 0) break;
            total += x;
            jumlah++;
        }

        double rata = (jumlah == 0) ? 0 : (double) total / jumlah;
        System.out.println("Rata-rata = " + rata);
    }
    
}
