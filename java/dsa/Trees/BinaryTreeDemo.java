import java.util.ArrayDeque;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }

    /**
     * displayBTree()
     * display each node with its child node in the order
     * node -> left_child right_child
     * @param root
     */
    static void displayBTree(Node root) {
        System.out.print(" " + root.data + "   ->  ");
        if (root.left != null) {
            System.out.print(root.left.data + "\t");
        } else {
            System.out.print("NULL\t");
        }
        if (root.right != null) {
            System.out.print(root.right.data);
        } else {
            System.out.print("NULL");
        }
    
        System.out.println();
        
        if (root.left != null) {
            displayBTree(root.left);
        }
        if (root.right != null) {
            displayBTree(root.right);
        }
    }

    static void createChild(Node root, Node ch1, Node ch2) {
        root.left = ch1;
        root.right = ch2;
    }

    static void createLeft(Node root, Node child) {
        root.left = child;
    }

    static void createRight(Node root, Node child) {
        root.right = child;
    }

    static void deleteNode(Node root, Node node) {
        if (root.left != null | root.right != null) {
            if (root.left.data == node.data) {
                root.left = null;
            } 
            else if (root.right.data == node.data) {
                root.right = null;
            }
        }

        if (root.left != null) {
            deleteNode(root.left, node);
        }
        if (root.right != null) {
            deleteNode(root.right, node);
        }
    }

    static void preOrder(Node root) {
        System.out.print(root.data + " ");    

        if (root.left != null) {
            preOrder(root.left);
        }
        if (root.right != null) {
            preOrder(root.right);
        }        
    }
    static void inOrder(Node root) {
        if (root.left != null) {
            inOrder(root.left);
        }
        
        System.out.print(root.data + " ");

        if (root.right != null) {
            inOrder(root.right);
        }    
    }
    static void postOrder(Node root) {
        if (root.left != null) {
            postOrder(root.left);
        }
        if (root.right != null) {
            postOrder(root.right);
        }

        System.out.print(root.data + " ");
    }
    static void bredthFirst(Node root) {
        ArrayDeque<Node> que = new ArrayDeque<>();
        que.add(root);
        while (que.isEmpty() == false) {
            Node temp = que.poll();
            System.out.print(temp.data + " ");
            if (temp.left != null) {
                que.add(temp.left);
            }
            if (temp.right != null) {
                que.add(temp.right);
            }
        }
    }

}

public class BinaryTreeDemo {
    public static void main(String[] args) {
        Node root = new Node(1);
        Node l1 = new Node(2);
        Node r1 = new Node(3);
        Node l2 = new Node(4);
        Node r2 = new Node(5);
        Node l3 = new Node(6);
        Node r3 = new Node(7);
        Node l4 = new Node(8);
        Node r4 = new Node(9);

        Node.createChild(root, l1, r1);
        Node.createChild(l1, l2, r2);
        Node.createChild(r1, l3, r3);
        Node.createChild(r2, l4, r4);

        // Node.createLeft(root, l1);
        // Node.createLeft(l1, l2);
        // Node.createLeft(r1, l3);

        // Node.createRight(root, r1);
        // Node.createRight(l1, r2);

        System.out.println("Node -> Left  Right");
        Node.displayBTree(root);

        System.out.println("Deleting a a Node");
        Node.deleteNode(root, r4);
        Node.displayBTree(root);
        System.out.println("Deleting a a Node");
        Node.deleteNode(root, l4);
        Node.displayBTree(root);

        System.out.println("Pre-Order Traversal: ");
        Node.preOrder(root);

        System.out.println("\nIn-Order Traversal: ");
        Node.inOrder(root);

        System.out.println("\nPost-Order Traversal: ");
        Node.postOrder(root);

        System.out.println("========================");
    }
}
