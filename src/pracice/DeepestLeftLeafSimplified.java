package pracice;
import java.util.*;

public class DeepestLeftLeafSimplified {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        int n = scanner.nextInt();
	        ArrayList<Integer>[] G = new ArrayList[n + 1];
	        for (int i = 1; i <= n; i++) {
	            G[i] = new ArrayList<>();
	        }

	        for (int i = 1; i < n; i++) {
	            int x = scanner.nextInt();
	            int y = scanner.nextInt();
	            G[x].add(y);
	            G[y].add(x);
	        }

	        Queue<Integer> nodeQueue = new LinkedList<>();
	        Queue<Integer> levelQueue = new LinkedList<>();
	        Queue<Boolean> isLeftQueue = new LinkedList<>();

	        int[] used = new int[n + 1];
	        used[1] = 1;

	        nodeQueue.offer(1);
	        levelQueue.offer(0);
	        isLeftQueue.offer(false);  // root has no parent, so not left or right

	        int deepestLevel = -1;
	        int deepestLeftLeaf = -1;

	        while (!nodeQueue.isEmpty()) {
	            int node = nodeQueue.poll();
	            int level = levelQueue.poll();
	            boolean isLeft = isLeftQueue.poll();

	            int childCount = 0;
	            for (int u : G[node]) {
	                if (used[u] == 0) {
	                    childCount++;
	                    used[u] = 1;

	                    boolean childIsLeft = (childCount == 1);  // consider first child as "left"
	                    nodeQueue.offer(u);
	                    levelQueue.offer(level + 1);
	                    isLeftQueue.offer(childIsLeft);
	                }
	            }

	            // Check if it's a leaf node (degree 1 and not root)
	            if (G[node].size() == 1 && node != 1) {
	                if (isLeft && level > deepestLevel) {
	                    deepestLevel = level;
	                    deepestLeftLeaf = node;
	                }
	            }
	        }

	        System.out.println("Deepest left leaf node: " + deepestLeftLeaf + " at level " + deepestLevel);
	    }
	}
