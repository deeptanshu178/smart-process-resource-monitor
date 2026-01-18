import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<PCB> processes = new ArrayList<>();
        ResourceManager rm = new ResourceManager();

        while (true) {
            System.out.println("\n1. Create Process");
            System.out.println("2. FCFS Scheduling");
            System.out.println("3. Deadlock Detection");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter PID Arrival Burst Priority: ");
                    processes.add(new PCB(
                            sc.nextInt(),
                            sc.nextInt(),
                            sc.nextInt(),
                            sc.nextInt()
                    ));
                    break;

                case 2:
                    Scheduler.fcfs(processes);
                    Scheduler.display(processes);
                    break;

                case 3:
                    rm.checkDeadlock();
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}
