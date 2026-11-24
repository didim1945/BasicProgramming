import java.util.Scanner;

public class BioskopWithScanner12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris, kolom, menu;
        String nama, pilihan;
        String [][] penonton = new String[4][2];

        do {
            System.out.println("\n===== BIOSKOP =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Input menu: ");
            menu = sc.nextInt();
            sc.nextLine();
                switch (menu) {
                    case 1:
                        while (true) {
                            System.out.print("Masukkan nama: ");
                            nama = sc.nextLine();
                            while (true) {
                                System.out.print("Masukkan baris: ");
                                baris = sc.nextInt();
                                System.out.print("Masukkan kolom: ");
                                kolom = sc.nextInt();
                                sc.nextLine();

                                if (baris < 1 || baris > penonton.length) {
                                    System.out.println("Baris tidak tersedia! Pilih baris 1 sampai " + penonton.length + ".");
                                } else if (kolom < 1 || kolom > penonton[baris - 1].length) {
                                    System.out.println("Kolom tidak tersedia! Pilih kolom 1 sampai " + penonton[baris - 1].length + ".");
                                } else if (penonton[baris - 1][kolom - 1] != null) {
                                    System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1] + ". Pilih kursi lain!");
                                } else {
                                    break;
                                }
                            }
                            penonton[baris - 1][kolom - 1] = nama;

                            System.out.print("Input penonton lainnya? (y/n): ");
                            pilihan = sc.nextLine();

                            if (pilihan.equalsIgnoreCase("n")) {
                                break;
                            }

                        }
                        break;
                case 2:
                    System.out.println("\n===== DAFTAR PENONTON =====");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            if (penonton[i][j] == null) {
                                System.out.printf("%s \t", " ***");
                            } else {
                                System.out.printf("%s \t", penonton[i][j]);
                            }
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.println("Thank you.");
                    break;
                default:
                    System.out.println("Menu tidak tersedia. Silakan input kembali!");
                    break;
            }
        } while (menu != 3);
        sc.close();
    }
}