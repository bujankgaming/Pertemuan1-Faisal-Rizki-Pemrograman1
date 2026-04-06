import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        // Deklarasi (Gunakan huruf kecil untuk variabel)
        try (Scanner input = new Scanner(System.in)) {
            // Deklarasi (Gunakan huruf kecil untuk variabel)
            String nama;
            int usia;
            
            System.out.print("Input Nama: ");
            nama = input.nextLine();
            System.out.println("Nama: " + nama);
            
            System.out.print("Input Usia: ");
            // Harus 'usia' karena di atas dideklarasikan 'usia'
            usia = input.nextInt();
            System.out.println("Usia: " + usia);
        }
    }
}