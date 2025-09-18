public class Main {
    public static void main(String[] args) {
        DecisionService<Decision> decisionService = new DecisionService<>();
        DecisionValidator decisionValidator = new DecisionValidator();
        UserInterface userInterface = new UserInterface(decisionService, decisionValidator);
        userInterface.start();
    }
}