package Entity;

import java.time.LocalDateTime;

public class Payment extends BaseEntity{
    private String paymentRefNumber;

    public Payment(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id, createdBy, createdAt, updatedAt);
    }

    public Payment(String paymentRefNumber){
        this.paymentRefNumber = paymentRefNumber;
    }
}
