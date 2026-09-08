package Oblig1;
import java.util.Scanner;

public class O1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Hva er bruttoinntekten din? ");
        double inntekt = scanner.nextDouble();

        double trinnskatt = 0;

        // Trinn 1: 1,7 %
        if (inntekt > 226100) {
            trinnskatt += (Math.min(inntekt, 318300) - 226100) * 0.017;
        }

        // Trinn 2: 4,0 %
        if (inntekt > 318300) {
            trinnskatt += (Math.min(inntekt, 725050) - 318300) * 0.04;
        }

        // Trinn 3: 13,7 %
        if (inntekt > 725050) {
            trinnskatt += (Math.min(inntekt, 980100) - 725050) * 0.137;
        }

        // Trinn 4: 16,8 %
        if (inntekt > 980100) {
            trinnskatt += (Math.min(inntekt, 1467200) - 980100) * 0.168;
        }

        // Trinn 5: 17,8 %
        if (inntekt > 1467200) {
            trinnskatt += (inntekt - 1467200) * 0.178;
        }

        System.out.printf("Du skal betale %.2f kr i trinnskatt.%n" + trinnskatt);
    }
}