/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package strategy;

public class HargaMember implements HargaStrategy {
    @Override
    public String getNamaKategori() {
        return "Member (Potongan Rp 5.000)";
    }

    @Override
    public double hitungTotal(int jumlah, double hargaSatuan) {
        return (jumlah * hargaSatuan) - 5000; // Potongan 5rb
    }
}
