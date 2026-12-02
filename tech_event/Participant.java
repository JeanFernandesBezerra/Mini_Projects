package tech_event;

public abstract class Participant {
    private String name;
    private String cpf;
    private String email;
    private boolean active;

    public Participant(String cpf, String name, String email) {
        PersonValidator.validateCpf(cpf);
        this.cpf = cpf;
        setName(name);
        setEmail(email);
        this.active = true;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        PersonValidator.validateName(name);
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        PersonValidator.validateEmail(email);
        this.email = email;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public abstract double ticketPrice();
}
