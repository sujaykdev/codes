import java.util.ArrayDeque;

import java.util.ArrayList;

class Node {
    int data;
    ArrayList<Node> child;
    
    Node(int data) {
        this.data = data;
        child = new ArrayList<>();
    }

    static void displayTree(Node root) {
        if (root.child.isEmpty() == true) {
            System.out.print(root.data);
        } else {
            System.out.print(root.data + " -> ");
        }

        for (Node ch : root.child) {
            System.out.print(ch.data + " ");
        }
        System.out.println();
        for (Node ch : root.child) {
            displayTree(ch);
        }        
    }

    static void createChild(Node node, Node ch) {
        node.child.add(ch);
    }

    static void preOrder(Node root) {
        System.out.print(root.data + " ");
        for (Node ch : root.child) {
            preOrder(ch);
        }
    }

    static void postOrder(Node root) {
        for (Node ch : root.child) {
            postOrder(ch);
        }
        System.out.print(root.data + " ");
    }

    static void bredthFirst(Node root) {
        ArrayDeque<Node> que = new ArrayDeque<>();
        que.add(root);
        while (que.isEmpty() == false) {
            Node temp = que.poll();
            System.out.print(temp.data + " ");
            for (Node ch : temp.child) {
                que.add(ch);
            }
        }
    }

    static boolean preOrderSearch(Node root, int key) {
        boolean res = false;
        System.out.println("\treturn: " + res);
        if (root.data == key) {
            System.out.println("\treturn: " + res);
            res = true;
        } else {
            System.out.println("\treturn: " + res);
            for (Node ch : root.child) {
                preOrderSearch(ch, key);
                System.out.println("\treturn: " + res);
            }
            System.out.println("\treturn: " + res);
        }
        return res;
    }

    static boolean postOrderSearch(Node root, int key) {
        boolean res = false;
        for (Node ch : root.child) {
            preOrderSearch(ch, key);
        }
        if (root.data == key) {
            res = true;
        } 
        return res;
    }

}


public class TreesDemo { 
    public static void main(String[] args) {
        Node root = new Node(1);
        Node c1 = new Node(2);
        Node c2 = new Node(3);
        Node c3 = new Node(4);
        Node c4 = new Node(5);
        Node c5 = new Node(6);
        Node c6 = new Node(7);

        Node.createChild(root, c1);
        Node.createChild(root, c2);
        
        Node.createChild(c1, c3);
        Node.createChild(c1, c4);
        Node.createChild(c1, c5);

        Node.createChild(c2, c6);
        
        System.out.println("Node -> Children");
        Node.displayTree(root);

        System.out.println("Pre-Order Traversal: ");
        Node.preOrder(root);

        System.out.println("\nPost-Order Traversal: ");
        Node.postOrder(root);

        System.out.println("\nBredth First Traversal: ");
        Node.bredthFirst(root);

        System.out.println("\nPre Order Search: ");
        if (Node.preOrderSearch(root, 5) == true) {
            System.out.println("Found the search element!");
        } else {
            System.out.println("Didn't find the search element!");
        }

        System.out.println("\nPost Order Search: ");
        if (Node.postOrderSearch(root, 5) == true) {
            System.out.println("Found the search element!");
        } else {
            System.out.println("Didn't find the search element!");
        }

    }
}