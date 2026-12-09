package Rekursif;
import java.util.Scanner;

public class Percobaan3 {
    static double hitungLaba(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + persenLaba / 100) * hitungLaba(saldo, tahun - 1, persenLaba));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah saldo awal: ");
        double saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun): ");
        int tahun = sc.nextInt();
        System.out.print("Persentase laba (%): ");
        double persenLaba = sc.nextDouble();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun : ");
        System.out.println(hitungLaba(saldoAwal, tahun, persenLaba));
    }
}