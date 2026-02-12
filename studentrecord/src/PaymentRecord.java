public class PaymentRecord {
    private String paymentId;
    private String date;
    private String description;
    private double amount;
    private double totalAmount;
    private String status; // Paid, Pending, Overdue
    private String paymentMethod;

    public PaymentRecord(String paymentId, String date, String description, 
                        double amount, double totalAmount, String status, String paymentMethod) {
        this.paymentId = paymentId;
        this.date = date;
        this.description = description;
        this.amount = amount;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }

    // Getters
    public String getPaymentId() { return paymentId; }
    public String getDate() { return date; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public String getPaymentMethod() { return paymentMethod; }

    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setAmount(double amount) { this.amount = amount; }
}
