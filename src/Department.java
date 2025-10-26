import java.util.HashSet;
import java.util.Set;

public
    class Department {

    private static Set<String> departmentNames = new HashSet<>();
    private Set<Employee> employees;

    private static int departmentCounter = 1;
    private final int id;
    private String name;

    private Department(String name) throws NotUniqueNameException {
        if(departmentNames.contains(name)) {
            throw new NotUniqueNameException("Department name: (" + name + ") already exists!");
        }
        this.id = departmentCounter++;
        this.name = name;
        this.employees = new HashSet<>();
        departmentNames.add(name);
    }

    public static synchronized Department createDepartment(String name) throws NotUniqueNameException {
        return new Department(name);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Set<Employee> getEmployees() {
        return this.employees;
    }

    public String getDepartmentName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Department ID: (" + this.id + ") | Name: " + this.name;
    }
}
