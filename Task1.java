import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        List<LoanAccount> result = new ArrayList<>();

        if (accounts == null) {
            return result;
        }

        Date today = new Date();

        for (LoanAccount account : accounts) {
            if (account != null && account.getDueDate() != null) {
                if (account.getDueDate().before(today)
                        && account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }
}