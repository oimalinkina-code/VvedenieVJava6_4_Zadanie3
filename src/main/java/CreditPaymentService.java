public class CreditPaymentService {

    public int calculate(double creditAmount, double yearPercent, double numberMonths) {
        int monthlyPayment; //Ежемесячный платеж

        double monthlyPercent; //Месячная ставка
        monthlyPercent = (yearPercent / 100) / 12;

        double numerator = monthlyPercent * Math.pow((1 + monthlyPercent), numberMonths); //Числитель

        double denominator = Math.pow((1 + monthlyPercent), numberMonths) - 1; //Знаменатель

        monthlyPayment = (int) (creditAmount * (numerator / denominator));

        return monthlyPayment;
    }

}
