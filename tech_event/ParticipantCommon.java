package tech_event;

public class ParticipantCommon extends Participant{

    public ParticipantCommon(String cpf, String name, String email){
        super(cpf, name, email);
    }

    @Override
    public double ticketPrice(){
        return 10.5;
    }

}
