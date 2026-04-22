/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package strategy;

public interface HargaStrategy {
    String getNamaKategori();
    double hitungTotal(int jumlah, double hargaSatuan);
}