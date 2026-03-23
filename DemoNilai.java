/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author muham
 */
public class DemoNilai {
    
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Nilai n = new Nilai();

        System.out.print("NPM : ");
        String npm = input.nextLine();

        System.out.print("Nama : ");
        String nama = input.nextLine();

        System.out.print("Nilai Absen : ");
        double absen = input.nextDouble();

        System.out.print("Nilai Tugas : ");
        double tugas = input.nextDouble();

        System.out.print("Nilai UTS : ");
        double uts = input.nextDouble();

        System.out.print("Nilai UAS : ");
        double uas = input.nextDouble();

        n.inputData(npm, nama, absen, tugas, uts, uas);
        n.hitungNilai();
        n.tampil();
    }
}
