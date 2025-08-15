package pracice;

public class Practicee {
	static int max=-1000;
	static int count=0;
	// Structure of a Binary Tree Node
		static class Node {
		    int data;
		    Node left, right;

		    Node(int v) {
		        data = v;
		        left = right = null;
		    }
		}
		    Node root;

		    // Function to print preorder traversal
		    public static void printPreorder(Node node,int nodeValue) {
		        if (node == null)
		            return;

		        // First deal with the node
//		        System.out.print(node.data + " ");

		        // Then recur on left subtree
		        printPreorder(node.left, nodeValue);

		        // Finally recur on right subtree
		        printPreorder(node.right, nodeValue);
		        if(max<count) {
		        	max=count;
		        }
		        nodeValue = node.data;
		        if(node.left!=null && node.right!=null) {
		        	if(node.left.data <node.data && node.right.data>node.data) {
		        		count+=3;
		        	}
		        }
		        System.out.print(node.data + " ");
		    }
		
	public static void main (String [] args) {
		Practicee tree = new Practicee();
	        // Constructing the binary tree
	        tree.root = new Node(15);
	        tree.root.right = new Node(17);
	        tree.root.left = new Node(11);
	        tree.root.left.right = new Node(13);
	        tree.root.left.right.left = new Node(12);
	        tree.root.left.right.right = new Node(14);
	        tree.root.left.left = new Node(9);
	        tree.root.left.left.right = new Node(10);
	        tree.root.left.left.left = new Node(7);
	        tree.root.left.left.left.left = new Node(5);
	        tree.root.left.left.left.right = new Node(8);

	        // Function call
	        System.out.println("Preorder traversal of binary tree is: ");
	        int count=0;
	        int nodeValue=0;
	        tree.printPreorder(tree.root,nodeValue);
	        System.out.println(count);
	        System.out.println(max +"This is the max");
	        
	}
}
