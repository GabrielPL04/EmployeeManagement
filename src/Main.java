import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Queue;
import java.util.LinkedList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public
    class Main {

    public static void main(String[] args) {

        try {
            Department engineering = Department.createDepartment("Engineering");
            Department hr = Department.createDepartment("HR");
            logToFile("Created departments: Engineering and HR");

            Specialist specialist1 = new Specialist("Anna", "Kowalska", LocalDate.of(1990, 1, 10), engineering, "Electrical");
            User user1 = new User("Paweł", "Nowak", LocalDate.of(1992, 3, 15), hr, "pnowak", "haslo123");
            Foreman foreman1 = new Foreman("Ewa", "Zielińska", LocalDate.of(1985, 7, 22), engineering, "ezielinska", "admin123");
            logToFile("Created employees: Specialist, User and Foreman");

            System.out.println("\n" + user1);
            System.out.println("The initials are changing...");
            user1.setName("Janek");
            user1.setSurname("Pielaszkiewicz");
            System.out.println(user1);
            System.out.println("The initials have been changed from P.N to J.P");
            logToFile("The initials have been changed from P.N to J.P");

            Team teamA = new Team("Alpha Team", foreman1);
            teamA.addEmployee(specialist1);
            teamA.addEmployee(user1);
            logToFile("Created team =Alpha Team= and added employees");

            System.out.println("\nDepartment Name: " + engineering.getDepartmentName());
            System.out.println("Employees in Department: " + engineering.getEmployees() + "\n");

            Queue<String> tasks = new LinkedList<>();
            tasks.add("Diagnose system");
            tasks.add("Replace fuse");
            tasks.add("Test functionality");

            Assignment assignment = new Assignment(true, tasks, teamA);
            logToFile("Created assignment with tasks");

            Thread assignmentThread = new Thread(assignment);
            assignmentThread.start();
            assignmentThread.join();
            logToFile("Assignment executed and finished");

            Work work1 = new Work(Work.workType.GENERAL, 3, "Initial inspection", null);
            Work work2 = new Work(Work.workType.ASSEMBLY, 7, "Assemble components", List.of(work1));
            Work work3 = new Work(Work.workType.DISASSEMBLY, 2, "Remove old unit", List.of(work2));
            work1.addNextWork(work2);
            work2.addNextWork(work3);
            logToFile("Created work chain: [inspection -> assembly -> disassembly]");

            work1.start();
            work1.join();
            work2.join();
            work3.join();
            logToFile("All work completed!");

        } catch(NotUniqueNameException | InterruptedException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static synchronized void logToFile(String message) {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("log.txt", true))) {
            bw.write("[" + LocalDateTime.now() + "] " + message + "\n");
        } catch(IOException e) {
            System.err.println("Failed to write log: " + e.getMessage());
        }
    }
}