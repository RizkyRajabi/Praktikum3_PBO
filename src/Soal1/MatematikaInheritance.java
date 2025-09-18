/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal1;

/**
 *
 * @author Rizky
 */
public class MatematikaInheritance {
    public static void main(String[] args) {
        // Membuat objek dari Matematika2
        Matematika2 mat2 = new Matematika2();

        int a = 10;
        int b = 5;

        System.out.println("Hasil Operasi dari Class Matematika:");
        System.out.println("Tambah: " + mat2.tambah(a, b));
        System.out.println("Kurang: " + mat2.kurang(a, b));
        System.out.println("Kali: " + mat2.kali(a, b));
        System.out.println("Bagi: " + mat2.bagi(a, b));

        System.out.println("\nHasil Operasi dari Class Matematika2:");
        System.out.println("Modulus: " + mat2.modulus(a, b));
    }
}
