package tech_event;

import java.util.Scanner;

public class EventConsoleUI {
    private final DataBank dataBank;
    private final Session session;
    private final Logs logs;
    private final Scanner scanner;

    public EventConsoleUI(DataBank dataBank, Session session, Logs logs) {
        this.dataBank = dataBank;
        this.session = session;
        this.logs = logs;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int option = 0;

        while (option != 8) {
            printMenu();
            try {
                option = Integer.parseInt(scanner.nextLine());
                handleOption(option);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid menu number.");
            } catch (InvalidRegistrationDataException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== TECH EVENT MANAGEMENT ===");
        System.out.println("1 - Register participant");
        System.out.println("2 - Check-in participant");
        System.out.println("3 - Check-out participant");
        System.out.println("4 - Deactivate participant");
        System.out.println("5 - Reactivate participant");
        System.out.println("6 - View full history");
        System.out.println("7 - View specific participant history");
        System.out.println("8 - Exit");
        System.out.print("Choose an option: ");
    }

    private void handleOption(int option) {
        switch (option) {
            // Annotation for me: Modern switch already includes a break – implemented in Java 14
            case 1 -> registerFlow();
            case 2 -> checkInFlow();
            case 3 -> checkOutFlow();
            case 4 -> deactivateFlow();
            case 5 -> reactivateFlow();
            case 6 -> logs.showLogsCheck();
            case 7 -> specificHistoryFlow();
            case 8 -> System.out.println("Exiting Tech Event System...");
            default -> System.out.println("Invalid option. Try again.");
        }
    }

    private void registerFlow() {
        System.out.print("CPF (11 digits): ");
        String cpf = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        Participant participant = new ParticipantCommon(cpf, name, email);
        dataBank.registerPeople(participant);
        System.out.println("Participant registered successfully!");
    }

    private void checkInFlow() {
        Participant participant = findParticipantOrThrow();
        session.checkIn(participant);
        System.out.println("Check-in completed for " + participant.getName() + ".");
    }

    private void checkOutFlow() {
        Participant participant = findParticipantOrThrow();
        session.checkOut(participant);
        System.out.println("Check-out completed for " + participant.getName() + ".");
    }

    private void deactivateFlow() {
        Participant participant = findParticipantOrThrow();
        dataBank.deactivatePeople(participant);
        System.out.println("Participant " + participant.getName() + " deactivated.");
    }

    private void reactivateFlow() {
        Participant participant = findParticipantOrThrow();
        dataBank.reactivatePeople(participant);
        System.out.println("Participant " + participant.getName() + " reactivated.");
    }

    private void specificHistoryFlow() {
        Participant participant = findParticipantOrThrow();
        logs.showLogsEspecific(participant);
    }

    private Participant findParticipantOrThrow() {
        System.out.print("Enter participant CPF: ");
        String cpf = scanner.nextLine();
        PersonValidator.validateCpf(cpf);

        Participant participant = dataBank.getPeople(cpf);
        if (participant == null) {
            throw new IllegalStateException("No participant found with CPF: " + cpf);
        }
        return participant;
    }

    public void close() {
        scanner.close();
    }
}
