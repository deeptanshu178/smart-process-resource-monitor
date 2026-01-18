public class DeadlockDetector {

    public static boolean isSafe(int[] available, int[][] max, int[][] alloc) {
        int n = max.length;
        int[] work = available.clone();
        boolean[] finish = new boolean[n];

        boolean progress;
        do {
            progress = false;
            for (int i = 0; i < n; i++) {
                if (!finish[i]) {
                    boolean canRun = true;
                    for (int j = 0; j < work.length; j++) {
                        if (max[i][j] - alloc[i][j] > work[j]) {
                            canRun = false;
                            break;
                        }
                    }
                    if (canRun) {
                        for (int j = 0; j < work.length; j++) {
                            work[j] += alloc[i][j];
                        }
                        finish[i] = true;
                        progress = true;
                    }
                }
            }
        } while (progress);

        for (boolean f : finish) {
            if (!f) return false;
        }
        return true;
    }
}
