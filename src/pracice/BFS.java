package pracice;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BFS {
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

        Queue<Integer> q = new LinkedList<>();
        int[] used = new int[n + 1];
        used[1] = 1;
        q.offer(1);
        q.offer(-1); // sentinel to mark level end

        while (!q.isEmpty()) {
            int node = q.poll();

            if (node == -1) {
                System.out.println(); // End of level
                if (!q.isEmpty()) {
                    q.offer(-1); // Mark next level
                }
                continue;
            }

            System.out.print(node + " ");
            for (int u : G[node]) {
                if (used[u] == 0) {
                    used[u] = 1;
                    q.offer(u);
                }
            }
        }
    }
}
