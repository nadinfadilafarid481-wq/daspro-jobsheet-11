import java.util.Scanner;

public class BankSampah26 {
    static Scanner sc = new Scanner(System.in);
    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Data Setoran ---");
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
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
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
    public static void main(String[] args) {
        System.out.print("Jumlah nasabah (N): ");
        int n = sc.nextInt();
        double[] setoran = inputSetoran(n);

        tampilSetoran(setoran);

        System.out.println("\nTotal setoran: " + totalSetoran(setoran) + " kg");

        System.out.println("\n--- Saldo Tiap Nasabah (Rp3.000/kg) ---");
        for (int i = 0; i < n; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.println("Nasabah ke-" + (i + 1) + ": Rp " + saldo);
        }

        int indeks = nasabahTerbanyak(setoran);
        System.out.println("\nSetoran terbesar: nasabah ke-" + (indeks + 1)+ " (indeks " + indeks + ") sebanyak " + setoran[indeks] + " kg");
    }
}