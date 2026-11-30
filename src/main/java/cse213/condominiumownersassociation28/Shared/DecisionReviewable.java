package cse213.condominiumownersassociation28.Shared;

import java.time.LocalDate;

public interface DecisionReviewable {
    void approve(String decidedBy, LocalDate date);

    void reject(String reason, String decidedBy, LocalDate date);
}
