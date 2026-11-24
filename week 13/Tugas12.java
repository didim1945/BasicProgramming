import java.util.Scanner;

public class Tugas12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;
        int [][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        for (int i = 0; i < survei.length; i++) {
            System.out.println("--- Responden ke-" + (i + 1) + " ---");
            for (int j = 0; j < survei[i].length; j++) {
                int jawaban;
                do {
                    System.out.print("Jawaban pertanyaan ke-" + (j + 1) + " (1-5): ");
                    jawaban = sc.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban harus antara 1-5!");
                    }
                } while (jawaban < 1 || jawaban > 5);
                survei[i][j] = jawaban;
            }
        }

        System.out.println("\n===== Rata-rata Setiap Responden =====");
        double totalSemua = 0;
        double rata2PerResponden = 0;
        for (int i = 0; i < survei.length; i++) {
            double totalPerResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalPerResponden += survei[i][j];
            }
            rata2PerResponden = totalPerResponden / survei[i].length;
            totalSemua += totalPerResponden;
            System.out.printf("Responden %d: %.2f\n",(i + 1), rata2PerResponden);
        }

        System.out.println("\n===== Rata-rata Setiap Pertanyaan =====");
        double rata2PerPertanyaan = 0;
        for (int j = 0; j < survei[0].length; j++) {
            double totalPerPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPerPertanyaan += survei[i][j];
            }
            rata2PerPertanyaan = totalPerPertanyaan / survei.length;
            System.out.printf("Pertanyaan %d: %.2f\n", (j + 1), rata2PerPertanyaan);
        }

        double rata2Semua = totalSemua / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);
        System.out.println("\n===== Rata-rata Keseluruhan =====");
        System.out.printf("Rata-rata keseluruhan: %.2f", rata2Semua);
        sc.close();
    }
}