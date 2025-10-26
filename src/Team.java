import java.util.HashSet;
import java.util.Set;

public
    class Team {

    private final Set<Employee> employees;

    private static int teamCounter = 1;
    private final int id;
    private final String name;
    private final Foreman foreman;

    public Team(String name, Foreman foreman) {
        this.id = teamCounter++;
        this.name = name;
        this.foreman = foreman;
        this.employees = new HashSet<>();
    }

    public void addEmployee(Employee employee) {
        if(employee instanceof User && !(employee instanceof Foreman)) {
            System.err.println("We cannot add the User to the Team!");
            return;
        }
        employees.add(employee);
    }

    public void addEmployee(Set<Employee> employees) {
        this.employees.addAll(employees);
    }

    public Set<Employee> getEmployees() {
        return this.employees;
    }

    @Override
    public String toString() {
        return "Team ID: (" + this.id + ") | Team Name: " + this.name +
                " | Foreman: " + this.foreman + " | EmployeesCount: " + employees.size();
    }
}
