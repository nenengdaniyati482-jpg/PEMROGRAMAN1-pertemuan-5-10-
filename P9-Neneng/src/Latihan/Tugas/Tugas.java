/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan.Tugas;

/**
 *
 * @author HELLO
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

public class Tugas {
    public static void main(String[] args) {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        String nama = "";
        double uang = 0;
        double persen = 0;

        try {
            // input nama
            System.out.print("Ketik nama anda : ");
            nama = input.readLine();

            // input uang
            System.out.print("Masukkan jumlah uang : ");
            uang = Double.parseDouble(input.readLine());

            // input persen
            System.out.print("Masukkan nilai persen (0-1) : ");
            persen = Double.parseDouble(input.readLine());

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan input!");
        }

        // FORMAT INDONESIA
        NumberFormat uangID = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        NumberFormat persenID = NumberFormat.getPercentInstance(new Locale("id", "ID"));

        // FORMAT US
        NumberFormat uangUS = NumberFormat.getCurrencyInstance(Locale.US);
        NumberFormat persenUS = NumberFormat.getPercentInstance(Locale.US);

        // FORMAT JERMAN
        NumberFormat uangDE = NumberFormat.getCurrencyInstance(Locale.GERMANY);
        NumberFormat persenDE = NumberFormat.getPercentInstance(Locale.GERMANY);

        // OUTPUT
        System.out.println("\n=== HASIL ===");
        System.out.println("Hello " + nama);

        System.out.println("\nFormat Indonesia:");
        System.out.println("Uang : " + uangID.format(uang));
        System.out.println("Persen : " + persenID.format(persen));

        System.out.println("\nFormat US:");
        System.out.println("Money : " + uangUS.format(uang));
        System.out.println("Percent : " + persenUS.format(persen));

        System.out.println("\nFormat Jerman:");
        System.out.println("Geld : " + uangDE.format(uang));
        System.out.println("Prozent : " + persenDE.format(persen));
    }
}