package Oblig1;

import java.util.Scanner;

public class O3 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Skriv inn et heltall");
        int heltall = scanner.nextInt();

        int fakultet = 1;

        for (int i = 1; i <= heltall; i++) {
            fakultet = fakultet * i;
        }
        System.out.print(fakultet);
    }
}
