package unitsandcoins;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class MoneyCalculatorTest {
    @Test
    public void testSimpleAmount() {
        assertEquals(
            List.of("1 penny"),
            MoneyCalculator.convertToCash(1)  // 1 cent
        );
    }

    @Test
    public void testSingulars() {
        assertEquals(
            List.of(
                "1 hundred",
                "1 twenty",
                "1 ten",
                "1 five"
            ),
            MoneyCalculator.convertToCash(13500)  // 135 dollars -> 13500 cents
        );
        assertEquals(
            List.of(
                "1 ten",
                "1 five",
                "1 one",
                "1 quarter",
                "1 dime",
                "1 nickel",
                "1 penny"
            ),
            MoneyCalculator.convertToCash(1641)  // $16.41 -> 1641 cents
        );

        assertEquals(
            List.of(
                "1 ten",
                "1 one"
            ), 
            MoneyCalculator.convertToCash(1100)  // $11 -> 1100 cents
        );    
    }

    @Test
    public void testPlurals() {
        assertEquals(
            List.of(
                "3 hundreds",
                "2 twenties",
                "4 ones",
                "2 quarters",
                "2 dimes",
                "3 pennies"
            ),
            MoneyCalculator.convertToCash(34473)  // $344.73 -> 34473 cents
        );
    }
    
    @Test
    public void testCents() {
        assertEquals(
            List.of(
                "1 quarter",
                "4 pennies"  
            ),
            MoneyCalculator.convertToCash(29)  // 29 cents
        );
    }
}
