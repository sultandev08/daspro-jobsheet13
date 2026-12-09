package Rekursif;
import java.util.Scanner;

public class Tugas1Genap {
    static int jumlahGenapRekursif(int n) {
        if (n <= 0) {
            return 0;
        }
        int suku = 2 * n;
        if (n == 1) {
            System.out.print(suku);
            return suku;
        } else {
            int totalSebelumnya = jumlahGenapRekursif(n - 1);
            System.out.print(" + " + suku);
            return totalSebelumnya + suku;
        }
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int suku = 2 * i;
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
        int hasilRekursif = jumlahGenapRekursif(n);
        System.out.println(" = " + hasilRekursif);

        System.out.println("Iteratif:");
        int hasilIteratif = jumlahGenapIteratif(n);
        System.out.println(" = " + hasilIteratif);
    }
}