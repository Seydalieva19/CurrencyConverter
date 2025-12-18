public class USD implements Currency {

    private double rate = 1.7;

    @Override
    public double convertToAZN(double amount) {
        double afterCommission = amount - (amount * CurrencyConverter.commissionRate);
        return afterCommission * rate;
    }
}
