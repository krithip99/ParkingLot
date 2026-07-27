package Entity;

import Entity.Constants.GateType;

import java.time.LocalDateTime;

public class Gate extends BaseEntity{
    private int gateNumber;
    private Operator operator;
    private GateType gateType;

    public Gate(int id, String createdBy, LocalDateTime createdAt, LocalDateTime updatedAt) {
        super(id, createdBy, createdAt, updatedAt);
    }

    public int getGateNumber() {
        return gateNumber;
    }

    public void setGateNumber(int gateNumber) {
        this.gateNumber = gateNumber;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public GateType getGateType() {
        return gateType;
    }

    public void setGateType(GateType gateType) {
        this.gateType = gateType;
    }
}
