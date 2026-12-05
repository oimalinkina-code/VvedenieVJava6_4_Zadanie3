public class Main {

    public static void main(String[] args) {

        CreditPaymentService service = new CreditPaymentService();

        double creditAmountTest;
        double yearPercentTest;
        double numberMonthsTest;

        creditAmountTest = 1_000_000;
        yearPercentTest = 9.99;

        numberMonthsTest = 12;
        System.out.println("Ежемесячный платёж при сроке кредита 1 год " +
                service.calculate(creditAmountTest, yearPercentTest, numberMonthsTest) + " руб");

        numberMonthsTest = 24;
        System.out.println("Ежемесячный платёж при сроке кредита 2 года " +
                service.calculate(creditAmountTest, yearPercentTest, numberMonthsTest) + " руб");

        numberMonthsTest = 36;
        System.out.println("Ежемесячный платёж при сроке кредита 3 года " +
                service.calculate(creditAmountTest, yearPercentTest, numberMonthsTest) + " руб");
    }
}
