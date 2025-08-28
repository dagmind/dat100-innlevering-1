import java.util.Scanner;

public class O1trinnskatt {
    public static void main (String[] args){

        int brutto;
        Scanner innData = new Scanner(System.in);

        System.out.println("Skriv inn bruttoinntekt:");
        brutto = innData.nextInt();

        double trinn1 = (306050-217401) * 0.017;
        double trinn2 = (697150-306051) * 0.04 + trinn1;
        double trinn3 = (942400-697151) * 0.137 + trinn2;
        double trinn4 = (1410750-942401) * 0.167 + trinn3;


        if (brutto >= 1410751){
            System.out.println("Skatt å betale: " + (((brutto - 1410750) * 0.177) + trinn4));
        } else if (brutto <= 1410750 && brutto >= 942401) {
            System.out.println("Skatt å betale: " + (((brutto - 942400) * 0.167) + trinn3));
        } else if (brutto <= 942400 && brutto >= 697151) {
            System.out.println("Skatt å betale: " + (((brutto - 697150) * 0.137) + trinn2));
        } else if (brutto <= 697150 && brutto >= 306051) {
            System.out.println("Skatt å betale: " + (((brutto - 306050) * 0.04) + trinn1));
        } else if (brutto <= 306050 && brutto >= 217401) {
            System.out.println("Skatt å betale: " + ((brutto - 217400) * 0.017));
        } else {
            System.out.println("Ingen trinnskatt");
        }

        innData.close();
    }
}
