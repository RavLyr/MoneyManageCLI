package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DataManager manager = new DataManager();
        manager.muatDariFile();

        int pilihan;
        do {
            System.out.println("\n=== SISTEM KEUANGAN ANAK KOS ===");
            System.out.println("1. Tambah Pengeluaran");
            System.out.println("2. Tampilkan Semua Pengeluaran");
            System.out.println("3. Hitung Total Pengeluaran");
            System.out.println("4. Simpan Data");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // clear buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Nama pengeluaran: ");
                    String nama = input.nextLine();
                    System.out.print("Jumlah (Rp): ");
                    double jumlah = input.nextDouble();
                    input.nextLine();
                    manager.tambahPengeluaran(new Pengeluaran(nama, jumlah));
                    System.out.println("✅ Pengeluaran berhasil ditambahkan!");
                    break;

                case 2:
                    manager.tampilkanSemua();
                    break;

                case 3:
                    double total = manager.hitungTotal();
                    System.out.println("💰 Total pengeluaran: Rp" + total);
                    break;

                case 4:
                    manager.simpanKeFile();
                    break;

                case 0:
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        input.close();
    }
}
