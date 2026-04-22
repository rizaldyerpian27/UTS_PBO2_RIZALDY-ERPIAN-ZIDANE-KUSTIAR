/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import model.Buah;
import strategy.HargaStrategy;
import factory.HargaStrategyFactory;
import java.util.Scanner;

public class TokoBuahApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("==============================");
        System.out.println("      SISTEM TOKO BUAH       ");
        System.out.println("==============================");
        
        System.out.print("Masukkan Nama Anda: ");
        String nama = input.nextLine();
        
        // 1. Membuat Daftar Buah (Menambahkan buah lain di sini)
        Buah[] daftarBuah = {
            new Buah("Apel Fuji", 5000),
            new Buah("Jeruk Sunkist", 3000),
            new Buah("Mangga Harum Manis", 7000),
            new Buah("Melon Madu", 15000)
        };
        
        // 2. Menampilkan Daftar Buah secara otomatis
        System.out.println("\n===== DAFTAR BUAH TERSEDIA =====");
        for (int i = 0; i < daftarBuah.length; i++) {
            System.out.println((i + 1) + ". " + daftarBuah[i].getNama() + " (Rp " + daftarBuah[i].getHargaSatuan() + ")");
        }
        
        System.out.print("\nPilih Buah (1-" + daftarBuah.length + "): ");
        int pilihanBuah = input.nextInt();
        
        // Validasi pilihan buah
        if (pilihanBuah < 1 || pilihanBuah > daftarBuah.length) {
            System.out.println("Pilihan buah tidak tersedia!");
            return;
        }
        
        Buah buahDipilih = daftarBuah[pilihanBuah - 1];
        
        System.out.print("Mau beli berapa banyak? ");
        int jumlah = input.nextInt();
        
        // 3. Memilih Kategori Pembeli
        System.out.println("\nPilih Kategori Pembeli:");
        System.out.println("1. Reguler (Harga Normal)");
        System.out.println("2. Grosir (Diskon 10%)");
        System.out.println("3. Member (Potongan Rp 5.000)");
        System.out.print("Pilihan (1/2/3): ");
        int pilihanKategori = input.nextInt();
        
        HargaStrategy strategi = HargaStrategyFactory.createStrategy(pilihanKategori);
        
        if (strategi != null) {
            double totalBayar = strategi.hitungTotal(jumlah, buahDipilih.getHargaSatuan());
            
            // Output Struk
            System.out.println("\n======= STRUK PEMBELIAN =======");
            System.out.println("Nama Pembeli : " + nama);
            System.out.println("Kategori     : " + strategi.getNamaKategori());
            System.out.println("Buah         : " + buahDipilih.getNama());
            System.out.println("Harga Satuan : Rp " + buahDipilih.getHargaSatuan());
            System.out.println("Jumlah       : " + jumlah + " biji");
            System.out.println("-------------------------------");
            System.out.println("TOTAL BAYAR  : Rp " + totalBayar);
            System.out.println("===============================");
        } else {
            System.out.println("Kategori tidak valid.");
        }
        
        System.out.println("Terima kasih sudah berbelanja!");
    }
}