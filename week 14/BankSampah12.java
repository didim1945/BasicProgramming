
import java.util.Scanner;

public class BankSampah12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        double harga = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        n = sc.nextInt();

        double[] setoran = inputSetoran(n, sc);

        tampilSetoran(setoran);

        double total = totalSetoran(setoran);
        System.out.println("\nTotal seluruh setoran: " + total + " kg");

        System.out.println("\n=== SALDO NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp" + hitungSaldo(setoran[i], harga));           
        }

        int indeks = nasabahTerbanyak(setoran);
        System.out.println("\nNasabah dengan setoran terbanyak: Nasabah ke-" + (indeks + 1));
        System.out.println("Berat setoran: " + setoran[indeks] + " kg");
        sc.close();
    }

    static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + ": ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double total, double harga) {
        double saldo = total * harga;
        return saldo;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }
        return indeksTerbesar;
    }
}