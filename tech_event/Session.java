package tech_event;

import java.util.HashSet;

public class Session {
    private HashSet<String> dataBankCheck = new HashSet<>();
    private Logs logs;

    // annotation for me: The Session receives the log manager upon creation
    public Session(Logs logs) {
        this.logs = logs;
    }

    public void checkIn(Participant participant) {
        if (!participant.getActive()) {
            throw new IllegalStateException("Inactive participant cannot check in.");
        }
        if (dataBankCheck.contains(participant.getCpf())) {
            throw new IllegalStateException("Participant already checked in.");
        }

        dataBankCheck.add(participant.getCpf());
        logs.registerLog(participant, "CHECK-IN");
    }

    public void checkOut(Participant participant) {
        if (!dataBankCheck.contains(participant.getCpf())) {
            throw new IllegalStateException("Participant is not checked in.");
        }

        dataBankCheck.remove(participant.getCpf());
        logs.registerLog(participant, "CHECK-OUT");
    }
}
