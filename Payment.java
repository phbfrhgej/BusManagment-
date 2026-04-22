public class Payment {
    private String paymentId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment() {
        this.paymentId = "";
        this.amount = 0.0;
        this.paymentMethod = "";
        this.paymentStatus = "Pending";
    }

    public Payment(String paymentId, double amount, String paymentMethod, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String processPayment() {
        if (amount <= 0) {
            paymentStatus = "Failed";
            return "Payment failed: amount must be positive.";
        }
        if (paymentMethod == null || paymentMethod.isBlank()) {
            paymentStatus = "Failed";
            return "Payment failed: invalid payment method.";
        }
        paymentStatus = "Completed";
        return "Payment of " + amount + " completed via " + paymentMethod + ".";
    }

    @Override
    public String toString() {
        return "Payment{" +
                "ID='" + paymentId + '\'' +
                ", Amount=" + amount +
                ", Method='" + paymentMethod + '\'' +
                ", Status='" + paymentStatus + '\'' +
                '}';
    }
}
