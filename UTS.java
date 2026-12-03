import java.util.Scanner;

public class UTS {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [] saldo = {3000000};
        int pinBenar = 2314;
        int percobaan = 0;
        boolean login = false;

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
                    SetorTunai(saldo, input);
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

    static void SetorTunai(int [] saldo, Scanner input) {
        System.out.println("Masukkan jumlah setor tunai: ");
        int jumlah = input.nextInt();
        saldo[0] += jumlah;
        if (jumlah > 100000) {
            System.out.println("Setor tunai berhasil\n Saldo Anda sekarang: Rp" + saldo[0]);
        } else{
            System.out.println("Minimal setor tunai adalah Rp100.000");
        }


    }
}





