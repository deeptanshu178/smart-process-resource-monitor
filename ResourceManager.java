public class ResourceManager {

    private int[] available = {3, 3, 2};

    private int[][] max = {
            {7, 5, 3},
            {3, 2, 2},
            {9, 0, 2}
    };

    private int[][] alloc = {
            {0, 1, 0},
            {2, 0, 0},
            {3, 0, 2}
    };

    public void checkDeadlock() {
        boolean safe = DeadlockDetector.isSafe(available, max, alloc);
        System.out.println(safe
                ? "System is in SAFE state."
                : "DEADLOCK RISK! Unsafe state detected.");
    }
}
