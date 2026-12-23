package binaryTree.part1;

import java.util.LinkedList;
import java.util.Queue;

public class BuildTreePreorder {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int idx = -1;
        // Time complexity O(n) Space complexity O(n)
        public static Node buildTree(int[] nodes){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }

        // Time complexity O(n) Space complexity O(n)/ O(h)
        public void printPreOrder(Node root){
            if(root == null){
                System.out.print(-1 + " ");
                return;
            }
            System.out.print(root.data + " ");
            printPreOrder(root.left);
            printPreOrder(root.right);
        }

        // Time complexity O(n) Space complexity O(n)/ O(h)
        public void printInorder(Node root){
            if(root == null){
                return;
            }

            printInorder(root.left);
            System.out.print(root.data + " ");
            printInorder(root.right);
        }

        // Time complexity O(n) Space complexity O(n)/ O(h)
        public void printPostorder(Node root){
            if(root == null){
                return;
            }

            printPostorder(root.left);
            printPostorder(root.right);
            System.out.print(root.data + " ");
        }

        // Time complexity O(n) Space complexity O(n)
        public void levelOrderTraversal(Node root){
            // Check if root is empty then the tree is empty so return
            if(root == null){
                return;
            }

            // Declare a Queue to make level order traversal
            Queue<Node> queue = new LinkedList<>();

            // add first node to the queue
            queue.add(root);
            // Add null to print next line in one level finished
            queue.add(null);

            while (!queue.isEmpty()){
                // Store the current node
                Node currentNode = queue.remove();
                // Check if the current node is empty then remove the current node and check if is empty then break and then print the next line and add the null into the queue to identify the level of tree.
                if(currentNode == null){
                    if(queue.isEmpty()){
                        break;
                    }else {
                        System.out.println();
                        queue.add(null);
                    }
                    // else print the current node amd remove then add the left side node and right side node
                }else {
                    System.out.print(currentNode.data + " ");
                    if(currentNode.left != null){
                        queue.add(currentNode.left);
                    }
                    if(currentNode.right != null){
                        queue.add(currentNode.right);
                    }
                }
            }

        }

        // Time complexity O(n) Space complexity O(n)
        public void levelOrderTraversalCleanerVersion(Node root) {
            if (root == null) {
                return;
            }

            Queue<Node> queue = new LinkedList<>();
            queue.add(root);

            while (!queue.isEmpty()) {
                int levelSize = queue.size();

                for (int i = 0; i < levelSize; i++) {
                    Node currentNode = queue.poll();
                    System.out.print(currentNode.data + " ");

                    if (currentNode.left != null) {
                        queue.add(currentNode.left);
                    }
                    if (currentNode.right != null) {
                        queue.add(currentNode.right);
                    }
                }
                System.out.println();
            }
        }

        // Time complexity O(n) Space complexity O(n) / O(h)
        public int height(Node root){
            if(root == null){
                return 0;
            }

            // Calculate the left height
            int lh = height(root.left);
            // Calculate the right height
            int rh = height(root.right);

            // Return maximum height of the left node or right node and add 1 to his own root node
            return Math.max(lh,rh) + 1;
        }

        // Time complexity O(n) Space complexity O(n) / O(h)
        public int countOfNodes(Node root){
            // Base case
            if(root == null){
                return 0;
            }
            // Recursive work
            // Calculate total Left
            int totalLeft = countOfNodes(root.left);
            // Calculate total right
            int totalRight = countOfNodes(root.right);
            // Self work add two side and root node
            return (totalLeft + totalRight) + 1;
        }

        // Time complexity O(n) Space complexity O(n) / O(h)
        public int sumOfNodes(Node root){
            // Base case
            if(root == null){
                return 0;
            }

            // Calculate left side of nodes sum
            int leftSideSum = sumOfNodes(root.left);
            // Calculate right side of node sum
            int rightSideSum = sumOfNodes(root.right);
            // return sum of root and two side of roots total
            return (leftSideSum + rightSideSum + root.data);
        }
    }

    static void main(String[] args) {
        int[] nodes = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree binaryTree = new BinaryTree();
        Node root = BinaryTree.buildTree(nodes);
//        System.out.println(root.data);
//        binaryTree.printPreOrder(root);
//        binaryTree.printInorder(root);
//        binaryTree.printPostorder(root);
//        binaryTree.levelOrderTraversal(root);
//        System.out.println(binaryTree.height(root));
//        System.out.println(binaryTree.countOfNodes(root));
        System.out.println(binaryTree.sumOfNodes(root));

    }

}
