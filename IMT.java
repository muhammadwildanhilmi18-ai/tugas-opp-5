/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author muham
 */
public class IMT {

    double berat, tinggi, imt;
    String ket;

    void input(double berat, double tinggi){
        this.berat = berat;
        this.tinggi = tinggi;
    }

    void hitung(){
        imt = berat / (tinggi * tinggi);

        if (imt < 18.5) {
            ket = "Berat Badan Kurang";
        } else if (imt <= 24.9) {
            ket = "Berat Badan Ideal";
        } else if (imt <= 29.9) {
            ket = "Berat Badan Lebih";
        } else if (imt <= 39.9) {
            ket = "Gemuk";
        } else {
            ket = "Sangat Gemuk";
        }
    }

    void tampil(){
        System.out.printf("IMT : %.2f\n", imt);
        System.out.println("Keterangan : " + ket);
    }
}
