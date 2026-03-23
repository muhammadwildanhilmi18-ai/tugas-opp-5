/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author muham
 */
public class DemoBelanja {
    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Belanja b = new Belanja();

        System.out.print("Total pembelian : ");
        double total = input.nextDouble();

        b.input(total);
        b.hitung();
        b.tampil();
    }

}
