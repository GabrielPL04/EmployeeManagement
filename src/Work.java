import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public
    class Work
    extends Thread {

public
    enum workType {
        GENERAL, ASSEMBLY, DISASSEMBLY, REPLACEMENT
    }

    private static final Map<Integer, Work> workMap = new HashMap<>();
    private final List<Work> waitingFor;
    private final List<Work> startsAfterThis;

    private static int workCounter = 1;
    private final int id;
    private final workType type;
    private final int workTime;
    private boolean isCompleted;
    private final String description;

    public Work(workType type, int workTime, String description, List<Work> waitingFor) {
        this.id = workCounter++;
        this.type = type;
        this.workTime = workTime;
        this.description = description;
        this.isCompleted = false;

        this.waitingFor = waitingFor != null ? waitingFor : new ArrayList<>();
        this.startsAfterThis = new ArrayList<>();
        workMap.put(this.id, this);
    }

    public static synchronized Work getWorkById(int id) {
        return workMap.get(id);
    }

    public void addNextWork(Work work) {
        startsAfterThis.add(work);
    }

    @Override
    public void run() {
        try {
            for(Work w : waitingFor) {
                w.join();
            }

            System.out.println(this);

            Thread.sleep(workTime * 1000L);
            this.isCompleted = true;

            System.out.print("[Work ID: (" + this.id + ") completed]\n");

            for(Work w : startsAfterThis) {
                w.start();
            }

        } catch(InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Work ID: (" + this.id + ") was interrupted.");
        }
    }

    public boolean isCompleted() {
        return this.isCompleted;
    }

    @Override
    public String toString() {
        return "\nWork ID: (" + this.id + ")\n" +
                "Type: " + this.type + "\n" +
                "Description: " + this.description + "\n" +
                "Work Time: " + this.workTime + "s\n" +
                "Completed: " + this.isCompleted + "\n" +
                "Waiting For: " + this.waitingFor.size() + "\n" +
                "Starts After This: " + this.startsAfterThis.size();
    }
}
