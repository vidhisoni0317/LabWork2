import java.math.BigDecimal;
import java.math.RoundingMode;

public class Task4 {

    public static void main(String[] args) {

        System.out.println("----- CALCULATION USING DOUBLE -----");

        double netPriceSoni = 9.99;
        double vatRateSoni = 0.23;

        System.out.println("Net price: " + netPriceSoni);

        double grossPriceSoni = netPriceSoni + (netPriceSoni * vatRateSoni);
        System.out.println("Gross price (with 23% VAT): " + grossPriceSoni);

        double totalGrossSoni = grossPriceSoni * 10000;
        System.out.println("Gross value for 10,000 items: " + totalGrossSoni);

        double totalNetSoni = totalGrossSoni / 1.23;
        System.out.println("Value excluding VAT again: " + totalNetSoni);


        System.out.println("\n----- CALCULATION USING BIGDECIMAL -----");

        BigDecimal netPriceBD = new BigDecimal("9.99");
        BigDecimal vatRateBD = new BigDecimal("0.23");

        System.out.println("Net price: " + netPriceBD);

        BigDecimal vatAmount = netPriceBD.multiply(vatRateBD);
        BigDecimal grossPriceBD = netPriceBD.add(vatAmount);

        System.out.println("Gross price (with VAT): " + grossPriceBD);

        BigDecimal quantity = new BigDecimal("10000");

        BigDecimal totalGrossBD = grossPriceBD.multiply(quantity);
        System.out.println("Gross value for 10,000 items: " + totalGrossBD);

        BigDecimal totalNetBD = totalGrossBD.divide(new BigDecimal("1.23"), 2, RoundingMode.HALF_UP);
        System.out.println("Value excluding VAT again: " + totalNetBD);


        System.out.println("\n----- CONCLUSION -----");
        System.out.println("Double calculations may produce rounding errors.");
        System.out.println("BigDecimal provides precise results and is recommended for financial calculations.");
    }
}