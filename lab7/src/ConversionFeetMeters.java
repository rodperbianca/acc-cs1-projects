/* Bianca Rodrigues Pereira
10/06/2025
lab7 exercise 6.9
(Conversions between feet and meters) */

public class ConversionFeetMeters {
    public static void main(String[] args) {
        System.out.println("Feet          Meters         |     Meters          Feet");
        System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - - - - - -");

        double x = footToMeter(1.0);
        double y = meterToFoot(20.0);
        double feet = 1.0;
        double meter = 20.0;

        while (meter <= 65.0 && feet <= 10.0) {
            System.out.printf("%2.1f          %2.3f           |     %.1f            %3.3f\n", feet , x , meter , y);
            feet++;
            meter +=5;
            x = footToMeter(feet);
            y= meterToFoot(meter);
        }
    }
    public static double footToMeter(double foot) {
        return 0.305 * foot;

    }
    public static double meterToFoot (double meter) {
        return 3.279 * meter;
    }
}