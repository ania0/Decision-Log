import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private final DecisionService<Decision> decisionService;
    private final DecisionValidator decisionValidator;

    public UserInterface(DecisionService<Decision> decisionService, DecisionValidator decisionValidator) {
        this.decisionService = decisionService;
        this.decisionValidator = decisionValidator;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1 - Dodaj decyzje");
            System.out.println("2 - Wyszukaj decyzje");
            System.out.println("3 - Wyjscie");
            System.out.print("Wybierz jedną z trzech opcji ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addDecision(scanner);
                    break;
                case 2:
                    searchDecisions(scanner);
                    break;
                case 3:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Błąd. Spróbuj ponownie");
            }
        }
    }

    private void addDecision(Scanner scanner) {
        System.out.print("Wpisz datę (RRRR-MM-DD): ");
        String dateInput = scanner.nextLine();
        LocalDate date;
        try {
           date = LocalDate.parse(dateInput);
            } catch (DateTimeParseException e) {
               System.out.println("Niepoprawny format daty. Użyj formatu RRRR-MM-DD.");
                return;
            }

        System.out.print("Wpisz osobę: ");
        String person = scanner.nextLine();
        System.out.print("Wpisz komponent: ");
        String component = scanner.nextLine();
        System.out.print("Wpisz stopień ważnosci od 1 do 5: ");
        int importanceLevel = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Podaj opis: ");
        String description = scanner.nextLine();

        Decision decision = new Decision(date, person, component, importanceLevel, description);
        if (decisionValidator.validate(decision)) {
            decisionService.addDecision(decision);
            System.out.println("Udało sie dodac decyzję");
        } else {
            System.out.println("Niepoprawne dane. Spróbuj ponownie");
        }
    }

    private void viewDecisions() {
        List<Decision> decisions = decisionService.viewDecisions();
        for (Decision decision : decisions) {
            System.out.println("Data: " + decision.getDate() +
                    ", Osoba: " + decision.getPerson() +
                    ", Komponent: " + decision.getComponent() +
                    ", Stopień ważnosci: " + decision.getImportance() +
                    ", Opis: " + decision.getDescription());
        }
    }

    private void searchDecisions(Scanner scanner) {
        System.out.println("1. Wyswietl wszystkie decyzje");
        System.out.println("2. Wyszukaj po osobie");
        System.out.println("3. Wyszukaj po komponencie");
        System.out.println("4. Wyszukaj po dacie");
        System.out.print("Wybierz opcję:  ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        List<Decision> decisions = new ArrayList<>();

        switch (choice) {
            case 1:
                decisions = decisionService.viewDecisions();
                break;
            case 2:
                System.out.print("Podaj osobę: ");
                String person = scanner.nextLine();
                decisions = decisionService.searchDecisions(person, null, null);
                break;
            case 3:
                System.out.print("Podaj komponent: ");
                String component = scanner.nextLine();
                decisions = decisionService.searchDecisions(null, component, null);
                break;
            case 4:
                System.out.print("Podaj datę (RRRR-MM-DD): ");
                LocalDate date = LocalDate.parse(scanner.nextLine());
                decisions = decisionService.searchDecisions(null, null, date);
                break;
            default:
                System.out.println("Niepoprawna opcja wybrana. Sprobuj ponownie");
                return;
        }

        if (decisions.isEmpty()) {
            System.out.println("Nie znaleziono decyzji spełniających te kryteria.");
        } else {
            for (Decision decision : decisions) {
                System.out.println("Data: " + decision.getDate() +
                        ", Osoba: " + decision.getPerson() +
                        ", Komponent: " + decision.getComponent() +
                        ", Poziom waznosci: " + decision.getImportance() +
                        ", Opis: " + decision.getDescription());
            }
        }

    }
}