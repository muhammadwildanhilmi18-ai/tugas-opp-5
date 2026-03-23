/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author muham
 */
public class Belanja {
    
    double total, diskon, bayar;

    void input(double total){
        this.total = total;
    }

    void hitung(){
        if (total < 50000) {
            diskon = 0.05 * total;
        } else {
            diskon = 0.20 * total;
        }

        bayar = total - diskon;
    }

    void tampil(){
        System.out.println("Total : " + total);
        System.out.println("Diskon : " + diskon);
        System.out.println("Bayar : " + bayar);
    }

}
