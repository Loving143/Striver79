package pracice;

import java.util.*;

public class LeftDeepestChildNode {
    static class NodeInfo {
        int node;
        int level;
        boolean isLeft;
        int parent;
        NodeInfo(int node, int level, boolean isLeft, int parent) {
            this.node = node;
            this.level = level;
            this.isLeft = isLeft;
            this.parent = parent;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Integer>[] G = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            G[i] = new ArrayList<>();
        }

        for (int i = 1; i <= n - 1; i++) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            G[x].add(y);
            G[y].add(x);
        }

        Queue<NodeInfo> q = new LinkedList<>();
        int[] used = new int[n + 1];

        q.offer(new NodeInfo(1, 0, false, -1)); // root
        used[1] = 1;

        int deepestLevel = -1;
        int deepestLeftLeaf = -1;

        while (!q.isEmpty()) {
            NodeInfo curr = q.poll();
            int node = curr.node;
            int level = curr.level;

            int childCount = 0;

            for (int u : G[node]) {
                if (used[u] == 0) {
                    childCount++;
                    used[u] = 1;

                    boolean isLeft = (childCount == 1); // assume first child is left
                    q.offer(new NodeInfo(u, level + 1, isLeft, node));
                }
            }

            // It's a leaf node
            if (G[node].size() == 1 && node != 1) {
                if (curr.isLeft && level > deepestLevel) {
                    deepestLevel = level;
                    deepestLeftLeaf = node;
                }
            }
        }

        System.out.println("Deepest left leaf node: " + deepestLeftLeaf + " at level " + deepestLevel);
    }
}

