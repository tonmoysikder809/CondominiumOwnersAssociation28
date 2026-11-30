package cse213.condominiumownersassociation28.Tonmoy_2311978.Model;

import java.io.Serializable;

public class DamageCharge implements Serializable {
    private String unitId;
    private double amount;
    private String status;

    public DamageCharge(String unitId, double amount, String status) {
        this.unitId = unitId;
        this.amount = amount;
        this.status = status;
    }
}
