public class PCB {
    int pid;
    int arrivalTime;
    int burstTime;
    int priority;

    int remainingTime;
    int waitingTime;
    int turnaroundTime;

    public PCB(int pid, int arrivalTime, int burstTime, int priority) {
        this.pid = pid;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        reset();
    }

    public void reset() {
        remainingTime = burstTime;
        waitingTime = 0;
        turnaroundTime = 0;
    }
}
