import java.util.Scanner;

public class KubusLimas12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int s, t, menu;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("\n--- LUAS PERSEGI ---");
                    System.out.print("Masukkan sisi: ");
                    s = sc.nextInt();
                    System.out.println("Luas persegi adalah " + luasPersegi(s));
                    break;
                case 2:
                    System.out.println("\n--- VOLUME KUBUS ---");
                    System.out.print("Masukkan sisi: ");
                    s = sc.nextInt();
                    System.out.println("Volume kubus adalah " + volumeKubus(s));
                    break;
                case 3:
                    System.out.println("\n--- LUAS PERMUKAAN KUBUS ---");
                    System.out.print("Masukkan sisi: ");
                    s = sc.nextInt();
                    System.out.println("Luas permukaan kubus adalah " + luasPermukaanKubus(s));
                    break;
                case 4:
                    System.out.println("\n--- VOLUME LIMAS PERSEGI ---");
                    System.out.print("Masukkan sisi: ");
                    s = sc.nextInt();
                    System.out.print("Masukkan tinggi: ");
                    t = sc.nextInt();
                    System.out.println("Volume limas persegi adalah " + volumeLimasPersegi(s, t));
                    break;
                default:
                    break;
            }
        } while (menu != 0);       
        sc.close();
    }

    static int luasPersegi(int s) {
        int luasPersegi = s * s;
        return luasPersegi;
    }

    static int volumeKubus(int s) {
        int volumeKubus = s * s * s;
        return volumeKubus;
    }

    static int luasPermukaanKubus(int s) {
        int luasPermukaanKubus = luasPersegi(s) * 6;
        return luasPermukaanKubus;
    }

    static double volumeLimasPersegi(int s, int t) {
        double volumeLimasPersegi = (double) luasPersegi(s) * t / 3;
        return volumeLimasPersegi;
    }
}