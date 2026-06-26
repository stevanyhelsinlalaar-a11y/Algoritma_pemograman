/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package praktikum3;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
/**
 *
 * @author MASTER CORE
 */
public class Praktikum3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
    System.out.print("Masukan nama Anda : ");
    String nama = br.readLine ();
    System.out.println("Masukan umur Anda : ");
    int umur = Integer.parseInt(br.readLine());
    System.out.println("masukan nilai IPK : ");
    double ipk = Double.parseDouble(br.readLine());
    System.out.println();
    System.out.println("===== DATA MAHASISWA =====");
    System.out.println("Nama : " + nama);
    System.out.println("Umur : " + umur + " tahun");
    System.out.printf("IPK : %.2f%n", ipk);
    br.close();
    
    

    
    
    

    }}