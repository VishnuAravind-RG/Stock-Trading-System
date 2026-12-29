import com.tanmay.spring.service.OrderLedger;
import com.tanmay.spring.service.TradeQuote;

public class QuoteCheck {
    public static void main(String[] args) {
        double[] prices = {99.99,100,499.99,500,1499.99,1500,2999.99,3000,9999.99,10000};
        int[] rates = {0,3,3,6,6,12,12,24,24,30};
        for (int i=0; i<prices.length; i++)
            if (new TradeQuote("Buy",1,prices[i]).percent != rates[i]) throw new AssertionError(i);
        TradeQuote buy = new TradeQuote("buy", 3, 100.50);
        TradeQuote sell = new TradeQuote("Sell", 3, 100.50);
        if (!buy.net.toPlainString().equals("310.55") || !sell.net.toPlainString().equals("292.45"))
            throw new AssertionError("Half-up rounding or direction");
        invalid(null, 1, 10);
        invalid("Hold", 1, 10);
        invalid("Buy", 0, 10);
        invalid("Sell", -1, 10);
        invalid("Sell", 1, Double.NaN);
        invalid("Buy", 1, Double.POSITIVE_INFINITY);
        invalid("Buy", 1, 0.001);
        System.out.println("Gross " + buy.gross + " | fee " + buy.fee +
                " | debit " + buy.net + " | proceeds " + sell.net);

        OrderLedger ledger = new OrderLedger();
        if (!"0.00".equals(ledger.getFlow())) throw new AssertionError("Empty ledger");
        ledger.record("buy", 3, 100.50);
        if (!"-310.55".equals(ledger.getFlow())) throw new AssertionError("Debit sign");
        ledger.record("Sell", 3, 100.50);
        ledger.record("Hold", 1, 100);
        ledger.record("Buy", 0, 1);
        ledger.record("Sell", 3, Double.NaN);
        if (ledger.getIncluded() != 2 || ledger.getSkipped() != 3
                || !"18.10".equals(ledger.getFees()) || !"-18.10".equals(ledger.getFlow())
                || !"292.45".equals(ledger.getProceeds()) || !"310.55".equals(ledger.getDebits()))
            throw new AssertionError("Round trip or invalid history");
        System.out.println("Flow " + ledger.getFlow() + " | excluded " + ledger.getSkipped());
    }

    static void invalid(String side, int quantity, double price) {
        try {
            new TradeQuote(side, quantity, price);
            throw new AssertionError("Accepted invalid quote");
        } catch (IllegalArgumentException expected) { }
    }
}
