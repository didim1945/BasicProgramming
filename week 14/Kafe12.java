import java.util.Scanner;

public class Kafe12 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("\nSelamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        System.out.println("\n===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("0. Keluar");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga12(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int besarDiskon = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            besarDiskon += total * 50 / 100;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            besarDiskon += total * 30 / 100;
        } 
        if (isMember) {
            besarDiskon += total * 10 / 100;
        }
        return besarDiskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String namaPelanggan = sc.nextLine();
        System.out.print("Apakah member (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.nextLine();
        if (!kodePromo.equalsIgnoreCase("diskon50") && !kodePromo.equalsIgnoreCase("diskon30")) {
            System.out.println("Kode promo invalid");
        }

        Menu(namaPelanggan, isMember);

        int pilihanMenu;
        int banyakItem;
        int totalBayar = 0;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            pilihanMenu = sc.nextInt();
            if (pilihanMenu == 0) {
                System.out.println("Terima kasih . . .");
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            banyakItem = sc.nextInt();
            if (banyakItem < 1) {
                System.out.println("Item harus lebih dari 0!");
                continue;
            }

            totalBayar += hitungTotalHarga12(pilihanMenu, banyakItem);

        } while (true);

        int besarDiskon = hitungDiskon(totalBayar, kodePromo, isMember);
        int totalSetelahDiskon = totalBayar - besarDiskon;

        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga  : Rp" + totalBayar);
        System.out.println("Besar diskon : Rp" + besarDiskon);
        System.out.println("Total bayar  : Rp" + totalSetelahDiskon);
        sc.close();
    }
}