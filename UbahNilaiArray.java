package Pertemuan6;
public class UbahNilaiArray {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Honda";
            }
        }

        for (int i = 0; i < mobil.length; i++) {
            System.out.println("Indeks " + i + " = " + mobil[i]);
        }
    }
    
}
