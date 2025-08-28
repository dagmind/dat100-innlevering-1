import java.util.Scanner;

public class O2karakterskala {
    public static void main (String [] args) {

        int poengsum;
        Scanner innData = new Scanner(System.in);


        for (int i = 0; i < 10; i++){

            System.out.println("Skriv inn poengsum (0-100): ");
            poengsum = innData.nextInt();

            while (poengsum > 100 || poengsum < 0){
                System.out.println("Ugyldig tall, skriv inn poengsum (0-100): ");
                poengsum = innData.nextInt();
            }

            if (poengsum <= 100 && poengsum >= 90) {
                System.out.println("Poeng: " + poengsum + " gir karakteren: A.");
            } else if (poengsum <= 89 && poengsum >= 80) {
                System.out.println("Poeng: " + poengsum + " gir karakteren: B.");
            } else if (poengsum <= 79 && poengsum >= 60) {
                System.out.println("Poeng: " + poengsum + " gir karakteren: C.");
            } else if (poengsum <= 59 && poengsum >= 50) {
                System.out.println("Poeng: " + poengsum + " gir karakteren: D.");
            } else if (poengsum <= 49 && poengsum >= 40) {
                System.out.println("Poeng: " + poengsum + " gir karakteren: E.");
            } else if (poengsum <= 39 && poengsum >= 0) {
                System.out.println("Poeng: " + poengsum + " gir karakteren: F.");
            } else {
                System.out.println("Ugyldig poengsum");
            }
        }



        innData.close();
    }

}
