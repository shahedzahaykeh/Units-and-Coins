package unitsandcoins;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MoneyCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an amount of money: $");
        double amountInDollars = scanner.nextDouble();  
        long amountInCents = Math.round(amountInDollars * 100);  

        List<String> cashDenominations = convertToCash(amountInCents);

        System.out.println("In currency, this is:");
        for (String denomination : cashDenominations) {
            System.out.println("  " + denomination);  
        }

        scanner.close();
    }

    /**
     * Lists the minimal combination of US bills and coins that add up to a given dollar amount.
     * 
     *  * @param amountInCents An amount in cents. Must be a non-negative integer.
     * @return A list of counts of cash denomations, e.g. "2 dimes", with one denomination
     *         per list element.
     */
    public static List<String> convertToCash(long amountInCents) {
        List<String> results = new ArrayList<>();  // Accumulates denominations

        amountInCents= computeDenomination(results, 10000, "hundred", "hundreds", amountInCents);
        amountInCents= computeDenomination(results, 5000, "fifty", "fifties", amountInCents);
        amountInCents= computeDenomination(results, 2000, "twenty", "twenties", amountInCents);
        amountInCents= computeDenomination(results, 1000, "ten", "tens", amountInCents);
        amountInCents= computeDenomination(results, 500, "five", "fives", amountInCents);
        amountInCents= computeDenomination(results, 100, "one", "ones", amountInCents);
        amountInCents= computeDenomination(results, 25, "quarter", "quarters", amountInCents);
        amountInCents= computeDenomination(results, 10, "dime", "dimes", amountInCents);
        amountInCents= computeDenomination(results, 5, "nickel", "nickels", amountInCents);
        amountInCents= computeDenomination(results, 1, "penny", "pennies", amountInCents);
        
        return results; 
    }    
        
    private static long computeDenomination(List<String> results, int i, String singular, String plural, long amountRemaining) {
        int count = (int) (amountRemaining / i);
        if (count == 1) {
            results.add(count + " " + singular);
        } else if (count > 1) {
            results.add(count + " " + plural);
        }
        return amountRemaining - (count * i);

    }
    
}
