import java.util.Scanner;

public class O3fakultet {
    public static void main (String[] args){

        long fakultet = 1;
        int n;
        Scanner innData = new Scanner(System.in);

        System.out.println("Skriv inn et heltall (tallet må være n > 0): ");
        n = innData.nextInt();

        if (n > 0){
            for (int i = 2; i <= n; i++){
                fakultet *= i;
            }
        } else {
            fakultet = 0;
        }

        System.out.println("Fakultet til: " + n + " er: " + fakultet);

        innData.close();
    }
}
