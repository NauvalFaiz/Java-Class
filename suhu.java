package Hal;

import java.util.Scanner;

public class suhu {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("Konversilah suhu dari Celcius ke Fahrenheit");
       int hasil = input.nextInt();
       System.out.println("Jawaban " +hasil * 9 / 5 + 32 );
       
    }
}
