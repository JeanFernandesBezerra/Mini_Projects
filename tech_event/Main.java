package tech_event;

public class Main {
    public static void main(String[] args) {
        DataBank dataBank = new DataBank();
        Logs logs = new Logs();
        Session session = new Session(logs);
        EventConsoleUI app = new EventConsoleUI(dataBank, session, logs);

        try {
            app.start();
        } catch (Exception e) {
            System.out.println("Critical unexpected error: " + e.getMessage());
        } finally {
            app.close();
            System.out.println("System resources released. Application terminated.");
        }
    }
}
