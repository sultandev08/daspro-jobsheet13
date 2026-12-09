package Rekursif;
import java.util.Scanner;

public class Tugas1Ganjil {
    static int jumlahGanjilRekursif(int n) {
        if (n <= 0) {
            return 0;
        }
        int suku = 2 * n - 1;
        if (n == 1) {
            System.out.print(suku);
            return suku;
        } else {
            int totalSebelumnya = jumlahGanjilRekursif(n - 1);
            System.out.print(" + " + suku);
            return totalSebelumnya + suku;
        }
    }

    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int suku = 2 * i - 1;
            total += suku;
            System.out.print(suku);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("Rekursif:");
        int hasilRekursif = jumlahGanjilRekursif(n);
        System.out.println(" = " + hasilRekursif);

        System.out.println("Iteratif:");
        int hasilIteratif = jumlahGanjilIteratif(n);
        System.out.println(" = " + hasilIteratif);
    }
}