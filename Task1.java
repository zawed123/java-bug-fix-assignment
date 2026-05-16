import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Initialize result list to avoid NullPointerException
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Handle null input list safely
        if (accounts == null) {
            return result;
        }

        for (LoanAccount account : accounts) {

            // FIX: Prevent NullPointerException if list contains null elements
            if (account == null) {
                continue;
            }

            // FIX: dueDate may be null for restructured accounts
            if (account.getDueDate() != null &&
                    account.getDueDate().before(new Date())) {

                // FIX: Exclude zero or negative outstanding balance accounts
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }
}

/*
 * Minimal placeholder class ONLY for compilation (no business logic added)
 */
class LoanAccount {

    private Date dueDate;
    private double outstandingBalance;
    private String accountId;

    public Date getDueDate() {
        return dueDate;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public String getAccountId() {
        return accountId;
    }
}