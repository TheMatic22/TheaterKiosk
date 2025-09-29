import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int age = 0;
        int Drinking_Age = 21;
        System.out.println("Enter your Age: ");
        age = input.nextInt();
        System.out.println("Enter Actual Drinking Age: ");
        Drinking_Age = input.nextInt();

        if (age >= Drinking_Age) {
            System.out.println("Your Age is greater than Drinking Age, so you get Wrist Band.");
        }
        else {
            System.out.println("Your too young! No Wrist Band for You!");
        }
    }
}