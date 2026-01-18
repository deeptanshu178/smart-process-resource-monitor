import java.util.*;

public class Scheduler {

    private static void reset(List<PCB> list) {
        for (PCB p : list) p.reset();
    }

    public static void fcfs(List<PCB> list) {
        reset(list);
        list.sort(Comparator.comparingInt(p -> p.arrivalTime));

        int time = 0;
        System.out.println("\nGantt Chart:");
        for (PCB p : list) {
            if (time < p.arrivalTime) time = p.arrivalTime;
            System.out.print("| P" + p.pid + " ");
            p.waitingTime = time - p.arrivalTime;
            time += p.burstTime;
            p.turnaroundTime = p.waitingTime + p.burstTime;
        }
        System.out.println("|");
    }

    public static void display(List<PCB> list) {
        System.out.println("\nPID\tWT\tTAT");
        for (PCB p : list) {
            System.out.println(p.pid + "\t" + p.waitingTime + "\t" + p.turnaroundTime);
        }
    }
}
