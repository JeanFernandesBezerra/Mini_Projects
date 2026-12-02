package tech_event;

import java.util.HashMap;

public class DataBank {

    private HashMap<String, Participant> dataBank = new HashMap<>();

    public void registerPeople(Participant participant) {
        if (dataBank.containsKey(participant.getCpf())) {
            throw new IllegalStateException(participant.getCpf() + " is already registered.");
        }

        dataBank.put(participant.getCpf(), participant);
    }

    public void deactivatePeople(Participant participant) {
        if (participant == null || !dataBank.containsKey(participant.getCpf())) {
            throw new IllegalStateException("Participant was not found.");
        }
        if (!participant.getActive()) {
            throw new IllegalStateException(participant.getCpf() + " is already inactive.");
        }
        participant.setActive(false);
    }

    public void reactivatePeople(Participant participant) {
        if (participant == null || !dataBank.containsKey(participant.getCpf())) {
            throw new IllegalStateException("Participant was not found.");
        }
        if (participant.getActive()) {
            throw new IllegalStateException(participant.getCpf() + " is already active.");
        }
        participant.setActive(true);
    }

    public Participant getPeople(String cpf) {
        return dataBank.get(cpf);
    }
}
