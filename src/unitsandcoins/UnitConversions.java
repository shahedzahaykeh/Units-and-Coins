package unitsandcoins;

/**
 * Unit Conversions for humorous units of measurement.
 *
 * @author Bret Jackson, Paul Cantrell, Libbey Shoop
 *
 * Acknowledgements:
 *   The Sheppy unit can be found on:
 *   https://en.wikipedia.org/wiki/List_of_humorous_units_of_measurement#Sheppey
 */
public class UnitConversions {
    /**
     * Converts the given distance in sheppeys to the corresponding distance in miles.
     */
    public static double sheppeysToMiles(double sheppeys) {
        return sheppeys * 0.875;
    }

    /**
     * Converts the given distance in miles to the corresponding distance in sheppeys.
     */
    public static double milesToSheppeys(double miles) {
        return miles * 1.143;
    }
}
