
import java.util.Scanner;

public class PermutasiString12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan string: ");
        String input = sc.nextLine();

        int n = input.length();
        long hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }

        for (int i = 0; i < n; i++) {

            boolean sudahDihitung = false;

            for (int j = 0; j < i; j++) {
                if (input.charAt(i) == input.charAt(j)) {
                    sudahDihitung = true;
                    break;
                }
            }

            if (!sudahDihitung) {
                int jumlah = 0;

                for (int j = 0; j < n; j++) {
                    if (input.charAt(i) == input.charAt(j)) {
                        jumlah++;
                    }
                }

                long pembagi = 1;

                for (int j = 1; j <= jumlah; j++) {
                    pembagi *= j;
                }

                hasil /= pembagi;
            }
        }

        System.out.println("Jumlah susunan string berbeda: " + hasil);

        sc.close();
    }
}
