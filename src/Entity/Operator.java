package Entity;

import java.time.LocalDateTime;

public class Operator extends BaseEntity{
    String name;

    public Operator(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id, createdBy, createdAt, updatedAt);
    }
}
