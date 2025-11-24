package Pertemuan6;
public class PenjumlahanMatriks {
    public static void main(String[] args) {
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Jumlah baris
        System.out.println("Jumlah per baris:");
        for (int i = 0; i < m.length; i++) {
            int total = 0;
            for (int j = 0; j < m[i].length; j++) total += m[i][j];
            System.out.println("Baris " + i + " total = " + total);
        }

        // Jumlah kolom
        System.out.println("\nJumlah per kolom:");
        for (int j = 0; j < m[0].length; j++) {
            int total = 0;
            for (int i = 0; i < m.length; i++) total += m[i][j];
            System.out.println("Kolom " + j + " total = " + total);
        }// TODO code application logic here
    }
    
}
