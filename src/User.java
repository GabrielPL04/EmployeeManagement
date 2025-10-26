import java.time.LocalDate;

public
    class User
    extends Employee {

    private String login;
    private String password;
    private String initials;

    public User(String firstName, String lastName, LocalDate birthDate, Department department, String login, String password) {
        super(firstName, lastName, birthDate, department);
        this.login = login;
        this.password = password;
        this.initials = (firstName.charAt(0) + "." + lastName.charAt(0)).toUpperCase();
    }

    public void setName(String name) {
        this.firstName = name;
        updateInitials();
    }

    public void setSurname(String surname) {
        this.lastName = surname;
        updateInitials();
    }

    private void updateInitials() {
        if(firstName != null && !firstName.isEmpty() && lastName != null && !lastName.isEmpty()) {
            this.initials = (firstName.charAt(0) + "." + lastName.charAt(0)).toUpperCase();
        } else {
            this.initials = "";
        }
    }

    @Override
    public String toString() {
        return super.toString() + " | Login: " + this.login + " | Initials: " + this.initials;
    }
}
