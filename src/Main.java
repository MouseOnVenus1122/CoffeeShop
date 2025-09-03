
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Number of Lattes?");
        int latteCount = scanner.nextInt();
        System.out.println("Price per Lattes?");
        double lattePrice = scanner.nextDouble();
        System.out.println("How much do you want to tip?");
        double tip = scanner.nextDouble();



        double total = latteCount * lattePrice + tip;
        boolean isMember = true;
        double finalTotal = total;
        if (isMember) {
            finalTotal *= 0.9;  //90% off
        }
        System.out.println("Total: $" +finalTotal);

        //Research findings:
        //double x = 5; is allowed since a whole number can be written or printed down as a decimal.
        //This process is called an implicit casting, where the Java compiler automatically converts the data type to another without explicit instructions.
        //int y = 5.5; cannot though because a decimal would not be able to be printed as a whole number, for this to work, we need to do explicit casting.
        //Which is when you explicitly tell the Java compiler to convert the data type to another one.

        System.out.println("\n---Experiment 1: Integer Division ---");
        System.out.println("How many cookies? ");
        int cookies = scanner.nextInt();
        System.out.println("How many kids? ");
        int kids = scanner.nextInt();

        int cookiesPerKid = cookies / kids;
        System.out.println("Each kid gets: " + cookiesPerKid + " cookies");
        double cookiesPerKidPrecise = (double) cookies / kids;
        System.out.println("Each kid gets: " + cookiesPerKidPrecise + " cookies");

        System.out.println("\n---Experiment 2: Bonus Points ---");
        int loyaltyPoints = 10;

        System.out.println("Points: " + loyaltyPoints);
        loyaltyPoints += 5; //Add 5
        System.out.println("After bonus" + loyaltyPoints);

        loyaltyPoints *= 2; //double for weekend promo
        System.out.println("After promo " + loyaltyPoints);
        int a = 5;
        int b = 5;
        int c = ++a;    //prefix: increment THEN assign
        int d = b++;    //postfix: assign THEN increment
        System.out.println("c = " + c + ", a = " + a);  //c = 6, a = 6
        System.out.println("d = " + d + ", b = " + b);  //d = 5, b = 6
        //This might matter when you want to add before the number is printed, or when you want to add the number after the number is printed.

        double itemPrice = 3.99;
        int quantity = 2;
        double subtotal = itemPrice * quantity;

        int roundedPrice  = (int) subtotal; //truncates decimal
        System.out.println("Rounded total: " + roundedPrice);

        // (int) Subtotal works because it was truncated to the decimal part by using (int) to a whole number, and then pushed into roundedPrice
        //The difference between  (int)3.99 and Math. round(3.99) is that (int)3.99 cuts off the decimal part, so it's just 3.
        // Math.round(3.99) rounds it to the nearest whole integer, so it would be 4.


        //Reflection Questions
        //1. When you store a double in an int, the decimal part will be truncated.
        //2. Because if its type is Int, then the decimal will be truncated, resulting in 2, not 2.5
        //3. You would use explicit casting when you are converting or storing a double into an int. It would be automatic if it’s the other way around, by which I mean Int to Double
        //4. When you have a score and its code is ++x, and when the game starts, the score starts from 1 instead of 0.
        //5. What surprised me the most about Java handling numbers was that Java would not compile stuff automatically, but only when you have “public static void main(String[] args) “













    }
}
