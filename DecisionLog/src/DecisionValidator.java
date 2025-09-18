import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import static com.mysql.cj.util.TimeUtil.DATE_FORMATTER;

public class DecisionValidator {
    public boolean validate(Decision decision) {
        return decision.getPerson() != null && !decision.getPerson().isEmpty() &&
                decision.getComponent() != null && !decision.getComponent().isEmpty() &&
                decision.getImportance() >= 1 && decision.getImportance() <= 5 &&
                !decision.getDate().isAfter(LocalDate.now()) &&
                isDateFormatValid(decision.getDate().toString())
                && decision.getDescription() != null && !decision.getDescription().isEmpty();
    }
    private boolean isDateFormatValid(String date) {
       try {
              LocalDate.parse(date, DATE_FORMATTER);
                 return true;
           } catch (DateTimeParseException e) {
               return false;
              }
        }
}
