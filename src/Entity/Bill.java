package Entity;

import Entity.Constants.PaymentMode;

import java.time.LocalDateTime;

public class Bill extends BaseEntity{
    private double amount;
    private PaymentMode paymentMode;
    private Payment payment;
    private LocalDateTime exitTime;
    private Ticket ticket;

    public Bill(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id, createdBy, createdAt, updatedAt);
    }

    public Bill(){

    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public double getAmount() {
        return this.amount;
    }
}
