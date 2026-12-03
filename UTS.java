import java.util.Scanner;

public class UTS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [] saldo = {3000000};
        int pinBenar = 2314;
        int percobaan = 0;
        boolean login = false;
        String[] riwayat = new String[100];
        int jumlahTransaksi = 0;
        

        System.out.println("================================");
        System.out.println("       (ATM SIMULATION)");
        System.out.println("================================");

        while (percobaan < 3) {
            System.out.print("Masukkan PIN anda: ");
            int pin = input.nextInt();

            if (pin == pinBenar) {
                login = true;
                break;
            }

            percobaan++;
            System.out.println("PIN yang anda masukkan salah!");
        }

        if (!login) {
            System.out.println("Kartu anda dibekukan!");
            input.close();
            return;
        }

        System.out.println("Login berhasil");
        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    cekSaldo(saldo);
                    break;
                case 2:
                    jumlahTransaksi = SetorTunai(saldo, input, riwayat, jumlahTransaksi);
                    break;
                case 3:
                    jumlahTransaksi = TarikTunai(saldo, input, riwayat, jumlahTransaksi);
                    break;
                case 4:
                    riwayatTransaksi(riwayat, jumlahTransaksi);
                    break;
                case 5:
                    tampilanKeluar();
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    break;

            }
        } while (pilihan != 5);


        input.close();
    }

    static void tampilkanMenu() {
        System.out.println("================================");
        System.out.println("           MENU ATM");
        System.out.println("================================");
        System.out.println("1. Cek Saldo");
        System.out.println("2. Setor Tunai");
        System.out.println("3. Tarik Tunai");
        System.out.println("4. Riwayat Transaksi");
        System.out.println("5. Keluar");
        System.out.println("================================");
    }

    static void cekSaldo(int saldo[]) {
        System.out.println("Saldo Anda: Rp" + saldo[0]);
    }

    static int SetorTunai(int[] saldo, Scanner input, String[] riwayat, int jumlahTransaksi) {
        System.out.println("Masukkan jumlah setor tunai: ");
        int jumlah = input.nextInt();

        if (jumlah >= 100000) {
            saldo[0] += jumlah;
            riwayat[jumlahTransaksi] = "Setor Tunai: +Rp" + jumlah;
            jumlahTransaksi++;
            System.out.println("Setor tunai berhasil\nSaldo Anda sekarang: Rp" + saldo[0]);
        } else {
            System.out.println("Minimal setor tunai adalah Rp100.000");
        }
        return jumlahTransaksi;
    }

    static int TarikTunai(int[] saldo, Scanner input, String[] riwayat, int jumlahTransaksi) {
        System.out.println("Masukkan jumlah tunai yang ingin ditarik: ");
        int jumlah = input.nextInt();

        if (jumlah <= saldo[0]) {
            saldo[0] -= jumlah;
            riwayat[jumlahTransaksi] = "Tarik Tunai: -Rp" + jumlah;
            jumlahTransaksi++;
            System.out.println("Tarik tunai berhasil");
            System.out.println("Saldo Anda sekarang: Rp" + saldo[0]);
        } else {
            System.out.println("Saldo anda tidak cukup");
        }
        return jumlahTransaksi;
    }

    static void riwayatTransaksi(String[] riwayat, int jumlahTransaksi) {
        System.out.println("================================");
        System.out.println("       RIWAYAT TRANSAKSI");
        System.out.println("================================");

        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
        } else {
            System.out.println("Total transaksi: " + jumlahTransaksi);
            for (int i = 0; i < jumlahTransaksi; i++) {
                System.out.println((i + 1) + ". " + riwayat[i]);
            }
        }
    }

    static void tampilanKeluar() {
        System.out.println("================================");
        System.out.println(" Terima kasih telah menggunakan");
        System.out.println("          layanan ATM");
        System.out.println("================================");
    }
}