public class Ticket {
    private String event;
    private double price;
    private int seat;

    public Ticket(String event, double price, int seat) {
        event = event;
        price = price;
        seat = seat;
    }

    public void setPrice(double price) {
        if (price > 0) {
            price = price;
        }
    }

    public String describe() {
        return event + " seat " + seat + " $" + price;
    }

    public double totalWithFee(double feePercent) {
        double fee = price * feePercent / 100;
        double total = price + fee;
        return total;
    }
}
