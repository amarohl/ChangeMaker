import java.util.*;

public class Main {
    public static void main(String[] args) {
        // What is the most number of coins you can have
        // while still converting to the highest coin possible?
        Scanner in = new Scanner(System.in);

        System.out.println("Enter a dollar amount: ");
        double amount = in.nextDouble();
        change(amount);

        System.out.println("Do you have more money to convert? (Y/N): ");
        String userInput = in.nextLine().trim();
        if (userInput.equals("Y") )
        {
            System.out.println("Enter a dollar amount: ");
            amount = in.nextDouble();
            change(amount);
        }
         else if (userInput.equals("N") )
        {
            System.out.println("Thank you, have a nice day!");
            System.exit(0);
        }
    }
    public static void change(double amount) {
        Money money = new Money();
        if(amount < 0)
        {
            System.out.println("Amount is impossible, please input a positive number");
        } else
        {
            money.total = amount;
        }

        money.totalToPennies(money.total);
        money.convertToQuarters(money.pennies);
        money.convertToDimes(money.pennies);
        money.convertToNickles(money.pennies);
        money.convertToDimes(money.nickles);


        System.out.println(money);
    }
}