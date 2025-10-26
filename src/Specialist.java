import java.time.LocalDate;

public
    class Specialist
    extends Employee {

    private String specialization;

    public Specialist(String firstName, String lastName, LocalDate birthDate, Department department, String specialization) {
        super(firstName, lastName, birthDate, department);
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return super.toString() + " | Specialization: " + this.specialization;
    }
}
