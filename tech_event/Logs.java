package tech_event;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Logs {
    private ArrayList<String> logsCheck = new ArrayList<>();

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public void registerLog(Participant participant, String action) {
        LocalDateTime exactMoment = LocalDateTime.now();
        String formattedDateHour = exactMoment.format(FORMATTER);

        String record = "[" + formattedDateHour + "] CPF: " + participant.getCpf()
                + " | Name: " + participant.getName()
                + " | Action: " + action.toUpperCase();

        logsCheck.add(record);
    }

    public void showLogsCheck() {
        if (logsCheck.isEmpty()) {
            System.out.println("No logs registered yet.");
            return;
        }
        for (String log : logsCheck) {
            System.out.println(log);
        }
    }

    public void showLogsEspecific(Participant participant) {
        String targetCpf = "CPF: " + participant.getCpf();
        boolean found = false;

        for (String log : logsCheck) {
            if (log.contains(targetCpf)) {
                System.out.println(log);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No logs found for CPF: " + participant.getCpf());
        }
    }
}
