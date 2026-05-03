/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author HELLO
 */
import java.util.Scanner;

public class tugas {
    public static void main(String args[]) {

        float jumlahBarang, totalBelanja, minimal;
        String kategori = "";
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah barang: ");
        jumlahBarang = input.nextFloat();

        System.out.print("Masukkan total belanja: ");
        totalBelanja = input.nextFloat();

        // Kategori diskon berdasarkan total belanja
        if(totalBelanja >= 500000){
            kategori = "Diskon 30%";
        } else if(totalBelanja >= 300000){
            kategori = "Diskon 20%";
        } else if(totalBelanja >= 100000){
            kategori = "Diskon 10%";
        } else {
            kategori = "Tidak ada diskon";
        }

        // Syarat minimal barang
        minimal = jumlahBarang * 50 / 100;

        if(jumlahBarang < minimal){
            // BAGIAN B
            System.out.println("Tidak dapat diskon karena barang kurang");
        } else {
            // BAGIAN A
            System.out.println("Total Belanja : " + totalBelanja);
            System.out.println("Kategori      : " + kategori);
        }
    }
}
    
