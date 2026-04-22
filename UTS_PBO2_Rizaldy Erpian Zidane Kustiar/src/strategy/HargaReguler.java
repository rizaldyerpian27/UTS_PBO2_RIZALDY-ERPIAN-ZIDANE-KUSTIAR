/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package strategy;

public class HargaReguler implements HargaStrategy {
    @Override
    public String getNamaKategori() {
        return "Pembeli Reguler";
    }

    @Override
    public double hitungTotal(int jumlah, double hargaSatuan) {
        return jumlah * hargaSatuan; // Harga normal
    }
}
