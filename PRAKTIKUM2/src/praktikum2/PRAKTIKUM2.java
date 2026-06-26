/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package praktikum2;
import java.util.Scanner;
/**
 *
 * @author MASTER CORE
 */
public class PRAKTIKUM2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan nama Anda : ");
        String nama = sc.nextLine();
        System.out.print("Masukan umur Anda : ");
        int umur = sc.nextInt();
        System.out.print("Masukan nilai IPK : ");
        double ipk = sc.nextDouble();
        System.out.println();
        System.out.println("===== DATA MAHASISWA =====");
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " tahun");
        System.out.printf("IPK : %.2f%n", ipk);
        sc.close();
        
        
        
    }
    
}
