/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package praktikum2a;
import java.util.Scanner;
/**
 *
 * @author MASTER CORE
 */
public class Praktikum2a {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("=== KALKURATOR SEDERHANA ===");
        System.out.print("Masukkan bilangan pertama : ");
        double a = sc.nextDouble();
        System.out.print("Masukkan bilangan kedua : ");   
        double b = sc.nextDouble();
        System.out.println();
        System.out.println("Hasil Penjumlahan : " + (a + b));
        System.out.println("Hasil Pengurangan : " + (a- b));
        System.out.println("Hasil Perkalian : " + (a * b ));
        if (b != 0){
        System.out.printf("Hasil Pembagian : %.4f%n", (a / b));
        }else {
        System.out.println("Hasil pembagian : Tidak bisa dibagi nol!");
        }
        sc.close();
    }
    
}
