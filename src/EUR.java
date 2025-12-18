public class EUR implements Currency {

    private double rate = 1.8;

    @Override
    public double convertToAZN(double amount) {
        double afterCommission = amount - (amount * CurrencyConverter.commissionRate);
        return afterCommission * rate;
    }
}
