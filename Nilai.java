/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author muham
 */
public class Nilai {

    String npm, nama;
    double absen, tugas, uts, uas, akhir;
    String grade, ket;

    void inputData(String npm, String nama, double absen, double tugas, double uts, double uas){
        this.npm = npm;
        this.nama = nama;
        this.absen = absen;
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    void hitungNilai(){
        akhir = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);

        if (akhir <= 45) {
            grade = "E";
            ket = "KURANG SEKALI";
        } else if (akhir <= 55) {
            grade = "D";
            ket = "KURANG";
        } else if (akhir <= 65) {
            grade = "C";
            ket = "CUKUP";
        } else if (akhir <= 75) {
            grade = "B";
            ket = "BAIK";
        } else {
            grade = "A";
            ket = "ISTIMEWA";
        }
    }

    void tampil(){
        System.out.println("NPM : " + npm);
        System.out.println("Nama : " + nama);
        System.out.println("Nilai Akhir : " + akhir);
        System.out.println("Grade : " + grade);
        System.out.println("Keterangan : " + ket);
    }
}
