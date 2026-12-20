import java.io.*;
import java.util.*;

public class Main {

    // Orders loaded from orders.csv
    static List<String> orderIds = new ArrayList<>();
    static List<String> customerIds = new ArrayList<>();
    static List<Double> amounts = new ArrayList<>();
    static List<String> createdAts = new ArrayList<>();

    // Task 4: Custom Stack (array) and Queue (circular array)
    static String[] stack = new String[10];
    static int top = -1;

    static String[] queue = new String[10];
    static int front = 0, rear = 0, qSize = 0;

    public static void main(String[] args) throws IOException {
        loadOrders("orders.csv");
        System.out.println("Loaded " + orderIds.size() + " orders.\n");

        task1Search();
        task2Sorting();
        task3Duplicates();
        task4StackAndQueue();
        task5Refund();
    }

    // Load orders.csv (orderId, customerId, amount, createdAt)
    static void loadOrders(String fileName) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        br.readLine(); // skip header
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = line.split(",");
            orderIds.add(p[0]);
            customerIds.add(p[1]);
            amounts.add(Double.parseDouble(p[2]));
            createdAts.add(p[3]);
        }
        br.close();
    }

    // ==================== TASK 1: LINEAR VS BINARY SEARCH ====================
    static void task1Search() {
        System.out.println("--- TASK 1: Search (50,000 orders) ---");
        String[] ids = orderIds.toArray(new String[0]);
        Arrays.sort(ids);

        String target = "ORD50000";

        long t1 = System.nanoTime();
        int idx1 = linearSearch(ids, target);
        long linearNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        int idx2 = binarySearch(ids, target);
        long binaryNs = System.nanoTime() - t2;

        System.out.println("Target: " + target);
        System.out.println("Linear Search -> index " + idx1 + " | " + linearNs + " ns");
        System.out.println("Binary Search -> index " + idx2 + " | " + binaryNs + " ns\n");
    }

    static int linearSearch(String[] arr, String target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) return i;
        }
        return -1;
    }

    static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = arr[mid].compareTo(target);
            if (cmp == 0) return mid;
            if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // ==================== TASK 2: SORTING (DESCENDING) ====================
    static void task2Sorting() {
        System.out.println("--- TASK 2: Sorting by Amount (Descending) ---");

        // First 3 passes trace on a small sample
        double[] sample = {450, 1200, 300, 890, 1500, 620};
        System.out.println("Sample start: " + Arrays.toString(sample));
        selectionSortDesc(sample, true);

        // Benchmark on 10,000 records
        int n = 10_000;
        double[] a1 = new double[n];
        double[] a2 = new double[n];
        Double[] a3 = new Double[n];
        for (int i = 0; i < n; i++) {
            a1[i] = amounts.get(i);
            a2[i] = amounts.get(i);
            a3[i] = amounts.get(i);
        }

        long t1 = System.nanoTime();
        selectionSortDesc(a1, false);
        double selectionMs = (System.nanoTime() - t1) / 1_000_000.0;

        long t2 = System.nanoTime();
        mergeSortDesc(a2, 0, a2.length - 1);
        double mergeMs = (System.nanoTime() - t2) / 1_000_000.0;

        long t3 = System.nanoTime();
        Arrays.sort(a3, Collections.reverseOrder());
        double builtInMs = (System.nanoTime() - t3) / 1_000_000.0;

        System.out.printf("Selection Sort O(n^2)     : %.2f ms%n", selectionMs);
        System.out.printf("Merge Sort     O(n log n) : %.2f ms%n", mergeMs);
        System.out.printf("Built-in Sort             : %.2f ms%n%n", builtInMs);
    }

    static void selectionSortDesc(double[] arr, boolean trace) {
        for (int i = 0; i < arr.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[max]) max = j;
            }
            double temp = arr[i];
            arr[i] = arr[max];
            arr[max] = temp;

            if (trace && i < 3) {
                System.out.println("Pass " + (i + 1) + ": " + Arrays.toString(arr));
            }
        }
    }

    static void mergeSortDesc(double[] arr, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSortDesc(arr, left, mid);
        mergeSortDesc(arr, mid + 1, right);
        mergeDesc(arr, left, mid, right);
    }

    static void mergeDesc(double[] arr, int left, int mid, int right) {
        double[] L = Arrays.copyOfRange(arr, left, mid + 1);
        double[] R = Arrays.copyOfRange(arr, mid + 1, right + 1);
        int i = 0, j = 0, k = left;
        while (i < L.length && j < R.length) {
            arr[k++] = (L[i] >= R[j]) ? L[i++] : R[j++];
        }
        while (i < L.length) arr[k++] = L[i++];
        while (j < R.length) arr[k++] = R[j++];
    }

    // ==================== TASK 3: DUPLICATE DETECTION ====================
    static void task3Duplicates() {
        System.out.println("--- TASK 3: Duplicate Detection (HashMap) ---");
        Map<String, String> seen = new HashMap<>();
        int count = 0;

        for (int i = 0; i < orderIds.size(); i++) {
            String minute = createdAts.get(i).substring(0, 16); // yyyy-MM-dd HH:mm
            String key = customerIds.get(i) + "|" + amounts.get(i) + "|" + minute;

            if (seen.containsKey(key)) {
                System.out.println("Duplicate: " + orderIds.get(i) + " matches " + seen.get(key));
                count++;
            } else {
                seen.put(key, orderIds.get(i));
            }
        }
        System.out.println("Total duplicates: " + count);
        System.out.println("Time: O(n) | Space: O(n)\n");
    }

    // ==================== TASK 4: STACK & QUEUE ====================
    static void push(String val) {
        if (top < stack.length - 1) stack[++top] = val;
    }

    static String pop() {
        return (top >= 0) ? stack[top--] : null;
    }

    static void enqueue(String val) {
        if (qSize < queue.length) {
            queue[rear] = val;
            rear = (rear + 1) % queue.length;
            qSize++;
        }
    }

    static String dequeue() {
        if (qSize == 0) return null;
        String val = queue[front];
        front = (front + 1) % queue.length;
        qSize--;
        return val;
    }

    static void task4StackAndQueue() {
        System.out.println("--- TASK 4: Stack (Undo) & Queue (Dispatch) ---");

        // Custom Stack
        push("Edit 1: Address changed");
        push("Edit 2: Discount added");
        System.out.println("Custom Stack undo : " + pop());

        // Built-in Stack (ArrayDeque)
        Deque<String> builtInStack = new ArrayDeque<>();
        builtInStack.push("Edit 1: Address changed");
        builtInStack.push("Edit 2: Discount added");
        System.out.println("Built-in Stack undo: " + builtInStack.pop());

        // Custom Queue
        enqueue("ORD00001");
        enqueue("ORD00002");
        System.out.println("Custom Queue next : " + dequeue());

        // Built-in Queue (ArrayDeque)
        Queue<String> builtInQueue = new ArrayDeque<>();
        builtInQueue.offer("ORD00001");
        builtInQueue.offer("ORD00002");
        System.out.println("Built-in Queue next: " + builtInQueue.poll() + "\n");
    }

    // ==================== TASK 5: GREEDY VS DP ====================
    static void task5Refund() {
        System.out.println("--- TASK 5: Refund Change (Greedy vs DP) ---");

        int[] standard = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        System.out.println("Standard {500..1}, refund 788 -> Greedy: " + greedyCoins(788, standard));

        int[] tricky = {4, 3, 1};
        System.out.println("Tricky {1, 3, 4}, refund 6 -> Greedy: " + greedyCoins(6, tricky));
        System.out.println("Tricky {1, 3, 4}, refund 6 -> DP    : " + dpCoins(6, tricky));
    }

    static List<Integer> greedyCoins(int amount, int[] coins) {
        List<Integer> used = new ArrayList<>();
        for (int coin : coins) {
            while (amount >= coin) {
                used.add(coin);
                amount -= coin;
            }
        }
        return used;
    }

    static List<Integer> dpCoins(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        int[] choice = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a && dp[a - coin] + 1 < dp[a]) {
                    dp[a] = dp[a - coin] + 1;
                    choice[a] = coin;
                }
            }
        }

        List<Integer> used = new ArrayList<>();
        while (amount > 0) {
            used.add(choice[amount]);
            amount -= choice[amount];
        }
        return used;
    }
}
