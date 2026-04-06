import java.util.Scanner;

public class HitungNilaiDosen {
    public static void main(String[] args) {
            try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== PROGRAM HITUNG NILAI & GRADE (A-E) ===");
            
            // 1. Input & Hitung Bobot Kehadiran
            System.out.print("Masukkan Jumlah Kehadiran: ");
            double hadir = input.nextDouble();
            System.out.print("Masukkan Total Pertemuan: ");
            double realisasi = input.nextDouble();
            double b_Kehadiran = (hadir / realisasi) * 10;
            
            // 2. Input & Hitung Bobot Tugas (20%)
            System.out.print("Masukkan Nilai Tugas: ");
            double tugas = input.nextDouble();
            double b_Tugas = (tugas * 20) / 100;
            
            // 3. Input & Hitung Bobot UTS (30%)
            System.out.print("Masukkan Nilai UTS: ");
            double uts = input.nextDouble();
            double b_UTS = (uts * 30) / 100;
            
            // 4. Input & Hitung Bobot UAS (40%)
            System.out.print("Masukkan Nilai UAS: ");
            double uas = input.nextDouble();
            double b_UAS = (uas * 40) / 100;
            
            // Total Nilai Akhir
            double total = b_Kehadiran + b_Tugas + b_UTS + b_UAS;
            
            // Logika Menentukan Grade A, B, C, D, E
            String grade;
            if (total >= 80) {
                grade = "A";
            } else if (total >= 70) {
                grade = "B";
            } else if (total >= 60) {
                grade = "C";
            } else if (total >= 50) {
                grade = "D";
            } else {
                grade = "E";
            }
            
            // Tampilkan Hasil
            System.out.println("\n----------------------------");
            System.out.printf("TOTAL NILAI : %.2f%n", total);
            System.out.println("GRADE       : " + grade);
                System.out.println("----------------------------");
                }
        }
    }