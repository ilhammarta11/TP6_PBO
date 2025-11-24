package Pertemuan6;
import java.util.Scanner;
public class InputOutputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // a. Input jumlah elemen
        System.out.print("Masukkan jumlah elemen array: ");
        int n = sc.nextInt();
        int[] data = new int[n];

        // b. Isi array
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            data[i] = sc.nextInt();
        }

        System.out.println("\nData array dan indexnya:");
        for (int i = 0; i < n; i++) {
            System.out.println("Index " + i + " = " + data[i]);
        }

        // d. Jumlah seluruh elemen
        int total = 0;
        for (int x : data) total += x;
        double rata = (double) total / n;

        // e. Jumlah elemen genap
        int jmlGenap = 0;
        for (int x : data) if (x % 2 == 0) jmlGenap++;

        // f. Jumlah elemen ganjil
        int jmlGanjil = 0;
        for (int x : data) if (x % 2 != 0) jmlGanjil++;

        // g. Check hasil
        System.out.println("\nTotal = " + total);
        System.out.println("Rata-rata = " + rata);
        System.out.println("Jumlah genap = " + jmlGenap);
        System.out.println("Jumlah ganjil = " + jmlGanjil);

        // h. Urutkan (sorting)
        java.util.Arrays.sort(data);
        System.out.println("\nSetelah diurutkan:");
        for (int x : data) System.out.print(x + " ");
    }
    
}
