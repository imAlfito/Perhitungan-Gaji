import java.util.Scanner;
import java.text.DecimalFormat;

public class perhitungangaji {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###");

        // Input gaji pokok
        System.out.print("Masukkan gaji pokok: ");
        double gajiPokok = input.nextDouble();

        double gajitahunan = gajiPokok * 12;

        // Potongan BPJS Ketenagakerjaan (2%)
        double potonganBPJSKetenagaKerjaan = gajiPokok * 0.02;

        // Pilih kelas BPJS Kesehatan
        System.out.println("Pilih kelas BPJS Kesehatan:");
        System.out.println("1. Kelas 1 (Rp 42.000)");
        System.out.println("2. Kelas 2 (Rp 100.000)");
        System.out.println("3. Kelas 3 (Rp 150.000)");
        System.out.print("Masukkan pilihan: ");
        int pilihan = input.nextInt();

        double potonganBPJSKesehatan = 0;
        switch (pilihan) {
            case 1:
                potonganBPJSKesehatan = 42000;
                break;
            case 2:
                potonganBPJSKesehatan = 100000;
                break;
            default:
                potonganBPJSKesehatan = 150000;
                break;
        }

        // Potongan PTKP
        double PTKP = 54000000;
        double potonganPTKP = gajitahunan - PTKP;
        double gajibersihtahunan;
        double pajakPenghasilan = 0;

        // Menghitung Pph
        if (gajitahunan > PTKP) {
            if (potonganPTKP <= 60000000) {
                pajakPenghasilan = potonganPTKP * 0.05;
            }
            else if (potonganPTKP > 60000000 && potonganPTKP <= 250000000) {
                double lapisan1 = 60000000 * 0.05;
                double sisa = (potonganPTKP - 60000000) * 0.15;
                pajakPenghasilan = lapisan1 + sisa;
            }
            else if (potonganPTKP > 250000000 && potonganPTKP <= 500000000) {
                double lapisan1 = 60000000 * 005;
                double lapisan2 = (250000000 - 60000000) * 0.15;
                double sisa = (potonganPTKP - 250000000) * 0.25;
                pajakPenghasilan = lapisan1 + lapisan2 + sisa;
            }
            else if (potonganPTKP > 500000000 && potonganPTKP <= 5000000000L) {
                double lapisan1 = 60000000 * 005;
                double lapisan2 = (250000000 - 60000000) * 0.15;
                double lapisan3 = (500_000_000 - 250000000) * 0.25;
                double sisa = (potonganPTKP - 500_000_000) * 0.30;
                pajakPenghasilan = lapisan1 + lapisan2 + lapisan3 + sisa;
            } else {
                double lapisan1 = 60000000 * 005;
                double lapisan2 = (250000000 - 60000000) * 0.15;
                double lapisan3 = (500_000_000 - 250000000) * 0.25;
                double lapisan4 = (5_000_000_000L - 500_000_000) * 0.30;
                double sisa = (potonganPTKP - 5_000_000_000L) * 0.35;
                pajakPenghasilan = lapisan1 + lapisan2 + lapisan3 + lapisan4 + sisa;
            }

            // Hitung Gaji Bersih Tahunan yang Terkena Pph
            gajibersihtahunan = gajitahunan - pajakPenghasilan - (potonganBPJSKesehatan * 12) - (potonganBPJSKetenagaKerjaan * 12);
        } else {
            gajibersihtahunan = gajitahunan - (potonganBPJSKesehatan * 12) - (potonganBPJSKetenagaKerjaan * 12);
        }


        // Hitung gaji bersih bulanan
        double gajiBersih = gajibersihtahunan / 12;


        // Tampilkan hasil
        System.out.println("\nRincian Potongan");
        System.out.println("Gaji Bulanan : Rp " + df.format(gajiPokok));
        System.out.println("Gaji Tahunan : Rp " + df.format(gajitahunan));
        System.out.println("Potongan BPJS Ketenagakerjaan (2%) : Rp " + df.format(potonganBPJSKetenagaKerjaan));
        System.out.println("Potongan BPJS Kesehatan : Rp " + df.format(potonganBPJSKesehatan));
        System.out.println("Pajak Penghasilan (Pph) : " + df.format(pajakPenghasilan));
        System.out.println("---------------------------------------------");
        System.out.println("Gaji Bersih bulanan : Rp " + df.format(gajiBersih));
        System.out.println("Gaji Bersih Tahunan : Rp " + df.format(gajibersihtahunan));

        input.close();
    }
}
