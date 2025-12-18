import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Mebleqi daxil edin:");
        double amount = sc.nextDouble();

        Currency usd = new USD();
        Currency eur = new EUR();

        System.out.println(amount + " USD AZN-e " + usd.convertToAZN(amount));
        System.out.println(amount + " EUR AZN-e " + eur.convertToAZN(amount));


    }
}