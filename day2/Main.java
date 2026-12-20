import java.util.*;

public class Main {

    // Task 1: BST stored in simple parallel arrays (no extra Node class)
    static String[] bstVal = new String[50];
    static int[] left = new int[50];
    static int[] right = new int[50];
    static int root = -1;
    static int nodeCount = 0;

    public static void main(String[] args) {
        task1BST();
        task2HashTable();
        task3Graph();
        task4SlidingWindow();
        task5TwoPointers();
    }

    // ==================== TASK 1: BINARY SEARCH TREE ====================
    static int bstInsert(int node, String value) {
        if (node == -1) {
            int idx = nodeCount++;
            bstVal[idx] = value;
            left[idx] = -1;
            right[idx] = -1;
            return idx;
        }
        int cmp = value.compareTo(bstVal[node]);
        if (cmp < 0) left[node] = bstInsert(left[node], value);
        else if (cmp > 0) right[node] = bstInsert(right[node], value);
        return node;
    }

    static boolean bstSearch(int node, String target) {
        if (node == -1) return false;
        int cmp = target.compareTo(bstVal[node]);
        if (cmp == 0) return true;
        return (cmp < 0) ? bstSearch(left[node], target) : bstSearch(right[node], target);
    }

    static void inorder(int node) {
        if (node == -1) return;
        inorder(left[node]);
        System.out.print(bstVal[node] + " ");
        inorder(right[node]);
    }

    static void preorder(int node) {
        if (node == -1) return;
        System.out.print(bstVal[node] + " ");
        preorder(left[node]);
        preorder(right[node]);
    }

    static void postorder(int node) {
        if (node == -1) return;
        postorder(left[node]);
        postorder(right[node]);
        System.out.print(bstVal[node] + " ");
    }

    static void task1BST() {
        System.out.println("--- TASK 1: BST of 15 Product Categories ---");
        String[] categories = {
            "Electronics", "Clothing", "Books", "Home", "Sports",
            "Toys", "Beauty", "Grocery", "Automotive", "Garden",
            "Jewelry", "Music", "Shoes", "Watches", "Pets"
        };

        for (String c : categories) {
            root = bstInsert(root, c);
        }

        System.out.println("Search 'Books'     : " + bstSearch(root, "Books"));
        System.out.println("Search 'Furniture' : " + bstSearch(root, "Furniture"));

        System.out.print("Inorder   : ");
        inorder(root);
        System.out.print("\nPreorder  : ");
        preorder(root);
        System.out.print("\nPostorder : ");
        postorder(root);
        System.out.println("\n");
    }

    // ==================== TASK 2: HASH TABLE (CHAINING) VS HASHMAP ====================
    static int hashIndex(String key, int size) {
        return Math.abs(key.hashCode() % size);
    }

    static void putChain(List<List<String>> keys, List<List<String>> vals, String key, String val) {
        int idx = hashIndex(key, keys.size());
        keys.get(idx).add(key);
        vals.get(idx).add(val);
    }

    static String getChain(List<List<String>> keys, List<List<String>> vals, String key) {
        int idx = hashIndex(key, keys.size());
        List<String> bucketKeys = keys.get(idx);
        for (int i = 0; i < bucketKeys.size(); i++) {
            if (bucketKeys.get(i).equals(key)) return vals.get(idx).get(i);
        }
        return null;
    }

    static void task2HashTable() {
        System.out.println("--- TASK 2: Hash Table with Chaining vs HashMap ---");

        // Small table (size 5) to show a collision clearly
        int smallSize = 5;
        List<List<String>> smallKeys = new ArrayList<>();
        List<List<String>> smallVals = new ArrayList<>();
        for (int i = 0; i < smallSize; i++) {
            smallKeys.add(new ArrayList<>());
            smallVals.add(new ArrayList<>());
        }

        String[] sampleSkus = {"SKU10", "SKU11", "SKU15"};
        for (String sku : sampleSkus) {
            putChain(smallKeys, smallVals, sku, "Product-" + sku);
        }
        System.out.println("Collision demo (5 buckets):");
        System.out.println("  Bucket 0: " + smallKeys.get(0));
        System.out.println("  Bucket 1: " + smallKeys.get(1));

        // Compare lookup time on 100,000 SKUs
        int n = 100_000;
        List<List<String>> bigKeys = new ArrayList<>(n);
        List<List<String>> bigVals = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            bigKeys.add(new ArrayList<>());
            bigVals.add(new ArrayList<>());
        }
        Map<String, String> builtIn = new HashMap<>(n);

        for (int i = 1; i <= n; i++) {
            String sku = "SKU" + i;
            putChain(bigKeys, bigVals, sku, "Item-" + i);
            builtIn.put(sku, "Item-" + i);
        }

        String target = "SKU99999";

        long t1 = System.nanoTime();
        String r1 = getChain(bigKeys, bigVals, target);
        long customNs = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        String r2 = builtIn.get(target);
        long builtInNs = System.nanoTime() - t2;

        System.out.println("Lookup '" + target + "' in 100,000 SKUs:");
        System.out.println("  Custom Chaining -> " + r1 + " | " + customNs + " ns");
        System.out.println("  Built-in HashMap -> " + r2 + " | " + builtInNs + " ns\n");
    }

    // ==================== TASK 3: GRAPH (DEPLOYMENT ORDER + CYCLE) ====================
    static List<Integer> topoSort(int n, List<List<Integer>> graph) {
        int[] indegree = new int[n];
        for (int u = 0; u < n; u++) {
            for (int v : graph.get(u)) indegree[v]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int v : graph.get(u)) {
                indegree[v]--;
                if (indegree[v] == 0) q.offer(v);
            }
        }
        return order;
    }

    static void task3Graph() {
        System.out.println("--- TASK 3: Microservice Deployment Order (BFS / Kahn) ---");
        String[] services = {"inventory", "pricing", "auth", "cart", "payment", "shipping"};
        int n = services.length;

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        // Edge u -> v means u must be deployed before v
        graph.get(0).add(1); // inventory -> pricing
        graph.get(1).add(3); // pricing -> cart
        graph.get(2).add(3); // auth -> cart
        graph.get(3).add(4); // cart -> payment
        graph.get(4).add(5); // payment -> shipping

        List<Integer> order = topoSort(n, graph);
        System.out.print("Valid deployment order: ");
        for (int i = 0; i < order.size(); i++) {
            System.out.print(services[order.get(i)] + (i < order.size() - 1 ? " -> " : ""));
        }
        System.out.println();

        // Add circular dependency: cart -> inventory
        graph.get(3).add(0);
        List<Integer> cycleCheck = topoSort(n, graph);
        if (cycleCheck.size() < n) {
            System.out.println("With edge cart -> inventory: Circular dependency detected!\n");
        }
    }

    // ==================== TASK 4: SLIDING WINDOW (BUSIEST 3 HOURS) ====================
    static void task4SlidingWindow() {
        System.out.println("--- TASK 4: Busiest 3-Hour Window (Sliding Window) ---");
        int totalMinutes = 24 * 60; // 1440 minutes
        int window = 3 * 60;        // 180 minutes

        int[] rpm = new int[totalMinutes];
        Random rand = new Random(42);
        for (int i = 0; i < totalMinutes; i++) {
            rpm[i] = 50 + rand.nextInt(51); // normal traffic: 50-100 req/min
            if (i >= 18 * 60 && i < 21 * 60) {
                rpm[i] += 120; // evening peak: hours 18:00 - 21:00
            }
        }

        int currentSum = 0;
        for (int i = 0; i < window; i++) currentSum += rpm[i];

        int maxSum = currentSum;
        int bestStart = 0;

        for (int i = window; i < totalMinutes; i++) {
            currentSum += rpm[i] - rpm[i - window];
            if (currentSum > maxSum) {
                maxSum = currentSum;
                bestStart = i - window + 1;
            }
        }

        int bestEnd = bestStart + window - 1;
        System.out.printf("Busiest 3-hour window: %02d:%02d to %02d:%02d%n",
                bestStart / 60, bestStart % 60, bestEnd / 60, bestEnd % 60);
        System.out.println("Total requests in window: " + maxSum + "\n");
    }

    // ==================== TASK 5: TWO POINTERS (GIFT CARD PAIRS) ====================
    static void task5TwoPointers() {
        System.out.println("--- TASK 5: Pairs Adding Up to Gift-Card Value ---");
        int[] orders = {100, 200, 300, 400, 500, 600, 700, 800, 900};
        int giftCard = 1000;

        System.out.println("Sorted orders: " + Arrays.toString(orders));
        System.out.println("Gift-card value: " + giftCard);
        System.out.print("Pairs found: ");

        int left = 0, right = orders.length - 1;
        while (left < right) {
            int sum = orders[left] + orders[right];
            if (sum == giftCard) {
                System.out.print("(" + orders[left] + ", " + orders[right] + ") ");
                left++;
                right--;
            } else if (sum < giftCard) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println();
    }
}

