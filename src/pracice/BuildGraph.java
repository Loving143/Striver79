package pracice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import pracice.Practicee.Node;

public class BuildGraph {
	    static Map<Node, List<Node>> graph = new HashMap<>();

	    static void buildGraph(Node node, Node parent) {
	        if (node == null) return;

	        // Initialize adjacency list for current node
	        graph.putIfAbsent(node, new ArrayList<>());

	        if (parent != null) {
	            // Connect current node with parent
	            graph.putIfAbsent(parent, new ArrayList<>());
	            graph.get(node).add(parent);
	            graph.get(parent).add(node);
	        }

	        // Recursive build
	        buildGraph(node.left, node);
	        buildGraph(node.right, node);
	    }
	    
	    static int bfsLeafSum(Node root) {
	        buildGraph(root, null);

	        Queue<Node> queue = new LinkedList<>();
	        Set<Node> visited = new HashSet<>();

	        queue.offer(root);
	        visited.add(root);

	        int sum = 0;

	        while (!queue.isEmpty()) {
	            Node curr = queue.poll();

	            // Leaf check: only one neighbor and not the root
	            if (graph.get(curr).size() == 1 && curr != root) {
	                sum += curr.data;
	            }

	            for (Node neighbor : graph.get(curr)) {
	                if (!visited.contains(neighbor)) {
	                    visited.add(neighbor);
	                    queue.offer(neighbor);
	                }
	            }
	        }

	        return sum;
	    }

	

}