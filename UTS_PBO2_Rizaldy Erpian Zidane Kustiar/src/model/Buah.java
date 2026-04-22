/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

public class Buah {
    private String nama;
    private double hargaSatuan; // Pastikan namanya hargaSatuan

    public Buah(String nama, double hargaSatuan) {
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
    }

    public String getNama() { return nama; }
    public double getHargaSatuan() { return hargaSatuan; } // Pastikan ada method ini
}
