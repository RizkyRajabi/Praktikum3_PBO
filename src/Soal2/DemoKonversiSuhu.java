/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Soal2;

/**
 *
 * @author Rizky
 */
public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu k = new KonversiSuhu();
        KonversiSuhu2 k2 = new KonversiSuhu2();

        double celcius = 100;
        double fahrenheit = 212;

        System.out.println("Celcius ke Fahrenheit: " + k.celciusToFahrenheit(celcius));
        System.out.println("Celcius ke Reamur: " + k.celciusToReamur(celcius));
        System.out.println("Fahrenheit ke Reamur: " + k2.fahrenheitToReamur(fahrenheit));
    }
}