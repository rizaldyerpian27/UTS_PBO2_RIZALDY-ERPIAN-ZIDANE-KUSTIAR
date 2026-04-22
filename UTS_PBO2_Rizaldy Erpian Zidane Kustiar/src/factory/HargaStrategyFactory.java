/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package factory;

import strategy.*; // Ini penting untuk memanggil semua file di package strategy

public class HargaStrategyFactory {
    
    // Method ini akan dipanggil di Main untuk memilih strategi
    public static HargaStrategy createStrategy(int pilihan) {
        switch (pilihan) {
            case 1:
                return new HargaReguler();
            case 2:
                return new HargaGrosir();
            case 3:
                return new HargaMember();
            default:
                return null; // Jika user salah ketik angka
        }
    }
}