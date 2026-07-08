public class Main {
    public static void main(String[] args) {

        CurrencyConverter.setRate(26000);

        int vnd = 520000;

        double usd = CurrencyConverter.toUSD(vnd);

        System.out.println("Tỷ giá: " + CurrencyConverter.getRate());
        System.out.println("VND: " + vnd);
        System.out.println("USD: " + CurrencyConverter.formatUSD(usd));
    }
}
