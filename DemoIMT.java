/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author muham
 */
public class DemoIMT {
 
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        IMT i = new IMT();

        System.out.print("Berat badan (kg): ");
        double berat = input.nextDouble();

        System.out.print("Tinggi badan (cm): ");
        double tinggi = input.nextDouble() / 100;

        i.input(berat, tinggi);
        i.hitung();
        i.tampil();
    }
}
