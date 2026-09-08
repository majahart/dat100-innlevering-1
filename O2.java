package Oblig1;

import java.util.Scanner;

public class O2 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        int person = 0;

        while (person < 10) {
            System.out.println("Hvor mange poeng fikk du?");
            int karakter = scanner.nextInt();

            if (karakter<0 || karakter > 100) {
                System.out.println("Ulovelig tall, prøv en gang til.");
                continue;
            }
            if (karakter >= 0 && karakter <= 39) {
                System.out.println("Karakter F");
            }
            if (karakter >= 40 && karakter <= 49) {
                System.out.println("Karakteren E");
            }
            if (karakter >= 50 && karakter <= 59) {
                System.out.println("Karakteren D");
            }
            if (karakter >= 60 && karakter <= 79) {
                System.out.println("karakteren C");
            }
            if (karakter >= 80 && karakter <= 89) {
                System.out.println("karakteren B");
            }
            if (karakter >= 90 && karakter <= 100) {
                System.out.println("karakteren A");
            }

            person += 1;
        }
        scanner.close();
    }
}
