import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Kafe mashina");

        System.out.println("1- Esspresso");
        System.out.println("2- Caputino");
        System.out.println("3- Late");

        System.out.println("Tvoq izbor:");
        int izbor = input.nextInt();
        double cena = 0;
        String kafe = "";

        if (izbor == 1) {
            kafe = "Esspresso";
            cena = 1.50;
        } else if (izbor == 2) {
            kafe = "Caputino";
        } else if (izbor == 3) {
            kafe = "Late";
            cena = 2.5;
        } else {
            System.out.println("Nevaliden izbor");
            return;
        }

        System.out.println("Izbra " + kafe + " cena " + cena + "lv");

        System.out.println("Izberi nivo na zahar");
        System.out.println("1-bez zahar");
        System.out.println("2-malko zahar");
        System.out.println("3-sredna zahar");
        int zahar = input.nextInt();
        String nivoZahar = "";

        if (zahar == 1) nivoZahar = "bez zahar";
        else if (zahar == 2) nivoZahar = "malko zahar";
        else if (zahar == 3) nivoZahar = "sredna zahar";
        else{
            System.out.println("Nevalidna zahar");
            return;
        }

        System.out.println("Kolko pari imash?");
        double pari = input.nextDouble();

        if (pari < cena) {
            System.out.println("Nqmash dostatchno pari!");
        } else {
            double resto = pari - cena;
            System.out.println("Pechegvq se " + kafe + " + " + nivoZahar);
            System.out.println("Resto: " + resto + "lv");
            System.out.println("Blagodarq, hubav den!");
        }
    }
}