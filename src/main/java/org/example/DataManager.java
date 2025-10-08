package org.example;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class DataManager {
    private static final String FILE_PATH = "data_pengeluaran.json";
    private ArrayList<Pengeluaran> daftarPengeluaran = new ArrayList<>();

    // Tambah data baru
    public void tambahPengeluaran(Pengeluaran p) {
        daftarPengeluaran.add(p);
    }

    // Tampilkan semua data
    public void tampilkanSemua() {
        if (daftarPengeluaran.isEmpty()) {
            System.out.println("Belum ada pengeluaran.");
            return;
        }
        System.out.println("=== Daftar Pengeluaran ===");
        for (Pengeluaran p : daftarPengeluaran) {
            System.out.println("- " + p);
        }
    }

    // Hitung total pengeluaran
    public double hitungTotal() {
        double total = 0;
        for (Pengeluaran p : daftarPengeluaran) {
            total += p.getJumlah();
        }
        return total;
    }

    // Simpan ke file JSON
    public void simpanKeFile() {
        System.out.println("Lokasi penyimpanan: " + new File(FILE_PATH).getAbsolutePath());

        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            Gson gson = new Gson();
            gson.toJson(daftarPengeluaran, writer);
            System.out.println("✅ Data berhasil disimpan ke file JSON!");
        } catch (IOException e) {
            System.out.println("⚠️ Gagal menyimpan data: " + e.getMessage());
        }
    }

    // Muat dari file JSON
    public void muatDariFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("Belum ada file data, mulai baru...");

            return;
        }

        try (Reader reader = new FileReader(FILE_PATH)) {
            Gson gson = new Gson();
            Type listType = new TypeToken<ArrayList<Pengeluaran>>(){}.getType();
            daftarPengeluaran = gson.fromJson(reader, listType);
            System.out.println("✅ Data berhasil dimuat dari file JSON!");
        } catch (IOException e) {
            System.out.println("⚠️ Gagal memuat data: " + e.getMessage());
        }
    }
}

