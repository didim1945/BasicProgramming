import java.util.Scanner;

public class RekapLaundry12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumLayanan = sc.nextInt();
        String[] layanan = new String[jumLayanan];
        int[] harga = new int[jumLayanan];
        sc.nextLine();

        for (int i = 0; i < jumLayanan; i++) {
            System.out.println("Layanan ke-" + (i + 1));
            System.out.print("    Nama layanan: ");
            layanan[i] = sc.nextLine();
            System.out.print("    Harga per kg: Rp ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
        
        System.out.print("Masukkan jumlah hari: ");
        int jumHari = sc.nextInt();
        String[] hari = new String[jumHari];
        for (int i = 0; i < jumHari; i++) {
            hari[i] = "hari ke-" + (i + 1);
        }
        int[][] data = new int[jumLayanan][jumHari];

        inputData(data, layanan, hari, sc);

        tampilData(data, layanan, harga, hari);

        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        tampilLayananTerbanyak(data, layanan);

        System.out.println("\n=== HARI TERSIBUK ===");
        System.out.println("Hari: " + hari[hariTersibuk(data)]);

        hitungPendapatan(data, harga, layanan);
        sc.close();
    }

    static void inputData(int[][] data, String[] layanan, String[] hari, Scanner sc) {
        System.out.println("=== INPUT DATA LAUNDRY ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat cucian " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
            System.out.println();
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga, String[]  hari) {
        System.out.println("=== TABEL REKAP DATA LAUNDRY ===");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-12s", hari[j]);
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], harga[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf("%-12d", data[i][j]);
            }
            System.out.println();
        }
    } 

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int totalPerLayanan = 0;
        for (int j = 0; j < data[0].length; j++) {
            totalPerLayanan += data[idxLayanan][j];
        }
        return totalPerLayanan;   
    }

    static void tampilLayananTerbanyak(int[][] data, String[] layanan) {
        int idxTerbanyak = 0;
        for (int i = 0; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTerbanyak)) { // i = idxLayanan
                idxTerbanyak = i;
            }
        }
        System.out.println("\n=== LAYANAN TERBANYAK ===");
        System.out.println("Nama layanan: " + layanan[idxTerbanyak]);
        System.out.println("Total berat: " + totalPerLayanan(data, idxTerbanyak));
    }

    static int hariTersibuk(int[][] data) {
        int idxHariTerbesar = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxHariTerbesar = j;
            }
        }
        return idxHariTerbesar;
    }

    static void hitungPendapatan(int[][] data, int[] harga, String[] layanan) {
        int totalPendapatan = 0;
        System.out.println("\n=== PENDAPATAN LAUNDRY ===");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = harga[i] * totalPerLayanan(data, i);
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("--------------------");
        System.out.println("Total pendapatan: Rp " + totalPendapatan);
    }
}