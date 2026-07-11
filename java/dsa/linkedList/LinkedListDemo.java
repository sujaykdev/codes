class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    public static void display(Node h){
        Node temp = h;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            else {
                System.out.println();
            }
            temp = temp.next;
        } 
    }

    /**
     * 
     * @param head
     * 
     * exit cond: Node == null
     * print Node data 
     * print right arrow if not last Node
     * call rec with Node.next
     */
    public static void recDisplay(Node node) {
        if (node == null) {
            return;
        }

        System.out.print(node.data);
        if (node.next != null) {
            System.out.print(" -> ");            
        }
        else {
            System.out.println();
        }
        recDisplay(node.next);
    }

    /**
     * countNodes
     * 
     * Counting the number of nodes using recursions
     * @param node
     * @return count
     * 
     */
    public static int recCountNodes(Node node) {
        int count = 0;
        if (node == null) {
            return count;
        }

        return 1 + recCountNodes(node.next);
    }


    public static int loopCountNodes(Node node) {

        int count = 0;
        Node temp = node;
        while(temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    /**
     * addAtBegin
     * adds a node at the begin
     * @param node
     * @param newNode
     * 
     * newNode.next is head 
     */
    public static Node addAtBegin(Node head, Node newNode) {
        newNode.next = head;
        head = newNode;
        return head;
    }

    /**
     * addAtEnd
     * adds a node at the end
     * @param node
     * @param newNode
     * 
     * traverse through linked list to find null
     * if null is found at node then node.next is newNode
     */
    public static Node addAtEnd(Node node, Node newNode) {
        Node temp = node;

        while(temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return node;
    }

    /**
     * addAtMiddle
     * Adds a node at the middle
     * @param node
     * @param newNode
     * 
     * traverse through linked list till count == idx
     * at idx-1 node.next is newNode and at idx newNode.next is node of idx+1
     */
    public static Node addAtPos(Node node, Node newNode, int pos) {
        int count = 0;
        Node temp = node;
        while(temp.next != null) {
            count++;
            if (count == pos) {
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return node;
    }

    public static Node addBefNode(Node head, int val, Node newNode) {
        Node temp = head;
        while(temp != null) {
            if (temp.next.data == val) {
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    public static Node addAftNode(Node head, int val, Node newNode) {
        Node temp = head;
        while(temp != null) {
            if (temp.data == val) {
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    public static boolean loopSearch(Node head, int key) {
        Node temp = head;
        boolean res = false;
        while (temp != null) {
            if (temp.data == key) {
               res = true;
            }
            temp = temp.next;
        }
        return res;
    }

    public static boolean recSearch(Node head, int key) {
        Node temp = head;
        // boolean res = false;

        if (temp == null)
            return false;
        else if (temp.data == key)
            return true;

        return recSearch(temp.next, key);
    }

    public static Node delAtBegin(Node head) {
        head = head.next;
        return head;
    }       

    public static Node delAtEnd(Node head) {
        Node temp = head;
        while (temp.next.next != null) { // loop until last but 1
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }


    public static Node delAtPos(Node head, int val) {
        Node temp = head;
        if (val == temp.data) {
           return head.next;
        } 
        while (temp.next.data != val) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }

    public static Node delBefNode(Node head, int val) {
        Node temp = head;
        Node befNode = null;
        while (temp.next.data != val) {
            befNode = temp;
            temp = temp.next;
        }
        befNode.next = temp.next;
        return head;
    }

    public static Node delAftNode(Node head, int val) {
        Node temp = head;
        while(temp.data != val) {
            temp = temp.next;
        }
        temp.next = temp.next.next;

        return head;
    }
} 

class DoubleNode {
    int data;
    DoubleNode next;
    DoubleNode prev;

    DoubleNode(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    public static void display(DoubleNode node) {
        DoubleNode temp = node;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print(" <-> ");
            }
            else {
                System.out.println();
            }
            temp = temp.next;
        } 
    }

    public static void recDisplay(DoubleNode node) {
        if (node == null) {
            return;
        }

        System.out.print(node.data);
        if (node.next != null) {
            System.out.print(" <-> ");
        }
        else {
            System.out.println();
        }
        recDisplay(node.next);
    }

    public static int recCountNodes(DoubleNode node) {
        int count = 0;
        if (node == null) {
            return count;
        }

        return 1 + recCountNodes(node.next);
    }
    
    public static int loopCountNodes(DoubleNode node) {
        int count = 0;
        DoubleNode temp = node;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static DoubleNode addAtBegin(DoubleNode head, DoubleNode newNode){
        newNode.next = head;
        head.prev = newNode;
        // return head;
        return newNode;
    }

    public static DoubleNode addAtEnd(DoubleNode node, DoubleNode newNode) {
        DoubleNode temp = node;

        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
        return node;
    }

    public static DoubleNode addAtPos(DoubleNode node, DoubleNode newNode, int pos) {
        int count = 0;
        DoubleNode temp = node;
        while (temp.next != null) {
            count++;
            if (count == pos) {
                newNode.next = temp.next;
                temp.next.prev = newNode;
                temp.next = newNode;
                newNode.prev = temp;
                break;
            }
            temp = temp.next;
        }
        return node;
    }

    public static DoubleNode addBefNode(DoubleNode head, int val, DoubleNode newNode) {
        DoubleNode temp = head;
        DoubleNode befNode = null;
        while (temp.data != val) {
            befNode = temp;
            temp = temp.next;
        }        
        newNode.next = temp;
        newNode.prev = temp.prev;
        temp.prev = newNode;
        befNode.next = newNode;

        return head;
    }

    public static DoubleNode addAftNode(DoubleNode head, int val, DoubleNode newNode) {
        DoubleNode temp = head;
        DoubleNode aftNode = null;
        while (temp.data != val) {
            aftNode = temp.next;
            temp = temp.next;
        }        
        newNode.next = temp.next;
        newNode.prev = temp;
        temp.next = newNode;
        aftNode.prev = newNode;

        return head;
    }

    public static boolean loopSearch(DoubleNode head, int key) {
        DoubleNode temp = head;
        boolean res = false;
        while (temp != null) {
            if (temp.data == key) {
               res = true;
            }
            temp = temp.next;
        }
        return res;
    }

    public static boolean recSearch(DoubleNode head, int key) {
        DoubleNode temp = head;
        
        if (temp == null) {
            return false;
        } else if (temp.data == key) {
            return true;
        }

        return recSearch(temp.next, key);        
    }

    public static DoubleNode delAtBegin(DoubleNode head) {
        return head.next;
    }

    public static DoubleNode delAtEnd(DoubleNode head) {
        DoubleNode temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        
        return head;
    }

    public static DoubleNode delAtPos(DoubleNode head, int val) {
        DoubleNode temp = head;
        while(temp.next.data != val) {
            temp = temp.next;
        }
        temp.next = temp.next.next;        
        return head;
    }

    public static DoubleNode delBefNode(DoubleNode head, int val) {
        DoubleNode temp = head;
        DoubleNode befNode = null;
        DoubleNode aftNode = null;
        while (temp.next.data != val) {
            befNode = temp;
            aftNode = temp.next;
            temp = temp.next;
        }
        befNode.next = temp.next;
        aftNode.prev = befNode;        
        return head;
    }

    public static DoubleNode delAftNode(DoubleNode head, int val) {
        DoubleNode temp = head;
        DoubleNode aftNode = head;
        while(temp.data != val) {
            aftNode = temp.next.next;
            temp = temp.next;
        }
        temp.next = temp.next.next; 
        aftNode.prev = temp;
        return head;
    }
}


public class LinkedListDemo {
public static void main(String[] args) {
    System.out.println("\n----------Single Linked Lists:----------\n");
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        System.out.println();
        Node.display(head);   
       
        System.out.println("\nRecursive call");
        Node.recDisplay(head);
        
        int count = Node.recCountNodes(head);
        System.out.println("\nNumber of nodes Using recursion: " + count);
        
        count = Node.loopCountNodes(head);
        System.out.println("Number of nodes using loops: " + count);
        System.out.println("\nNumber of nodes Using recursion: " +  Node.recCountNodes(head));
        
        System.out.println("Adding a node at begin");
        Node start = new Node(0);
        head = Node.addAtBegin(head, start);
        Node.display(head);
        
        System.out.println("Adding a node at END");
        Node end = new Node(50);
        head = Node.addAtEnd(head, end);
        Node.display(head);
        
        System.out.println("Adding a node at given position");
        Node pos = new Node(25);
        head = Node.addAtPos(head, pos, 3);
        Node.display(head);
        
        System.out.println("Adding a node before given Node");
        Node bef = new Node(5);
        head = Node.addBefNode(head, 10, bef);
        Node.display(head);
        
        System.out.println("Adding a node after given Node");
        Node aft = new Node(15);
        head = Node.addAftNode(head, 10, aft);
        Node.display(head);
        
        System.out.println("Searching key using loops");
        boolean result = Node.loopSearch(head, 100);
        if (result == true) {
            System.out.println("Found key!");
        } else {
            System.out.println("key not found!");
        }
        
        System.out.println("Searching key using recursion");
        result = Node.recSearch(head, 25);
        if (result == true) {
            System.out.println("Found key!");
        } else {
            System.out.println("key not found!");
        }
        
        System.out.println("Deleting node at begin");
        head = Node.delAtBegin(head);
        Node.display(head);
        
        System.out.println("Deleting node at end");
        head = Node.delAtEnd(head);
        Node.display(head);
        
        System.out.println("Deleting the given node");
        head = Node.delAtPos(head, 20);
        Node.display(head);
        
        System.out.println("Deleting the node after the given node");
        head = Node.delAftNode(head, 10);
        Node.display(head);
        
        System.out.println("Deleting the node after the given node");
        head = Node.delBefNode(head, 30);
        Node.display(head);

        System.out.println("\n----------Double Linked Lists:----------\n");
        
        DoubleNode dHead = new DoubleNode(10);
        dHead.next = new DoubleNode(20);
        dHead.next.prev = dHead;
        dHead.next.next = new DoubleNode(30);
        dHead.next.next.prev = dHead.next;
        dHead.next.next.next = new DoubleNode(40);
        dHead.next.next.next.prev = dHead.next.next;
        
        System.out.print("Displaying using loops: ");
        DoubleNode.display(dHead);
        
        System.out.print("Displaying using recurion: ");
        DoubleNode.recDisplay(dHead);

        System.out.println("Counting nodes using recurion: " + count);
        count = DoubleNode.recCountNodes(dHead);

        System.out.println("Counting nodes using loop: " + count);        
        count = DoubleNode.loopCountNodes(dHead);
        
        System.out.println("Adding node at the beginning");
        DoubleNode first = new DoubleNode(0);
        dHead = DoubleNode.addAtBegin(dHead, first);
        DoubleNode.display(dHead);

        System.out.println("Adding node at the ending");
        DoubleNode last = new DoubleNode(50);
        dHead = DoubleNode.addAtEnd(dHead, last);
        DoubleNode.display(dHead);

        System.out.println("Adding node at the the given position");
        DoubleNode mid = new DoubleNode(25);
        dHead = DoubleNode.addAtPos(dHead, mid, 3);
        DoubleNode.display(dHead);       

        System.out.println("Adding node before the given node");
        DoubleNode befNode = new DoubleNode(5);
        dHead = DoubleNode.addBefNode(dHead, 10, befNode);
        DoubleNode.display(dHead);

        System.out.println("Adding node before the given node");
        DoubleNode aftNode = new DoubleNode(15);
        dHead = DoubleNode.addAftNode(dHead, 10, aftNode);
        DoubleNode.display(dHead);

        System.out.println("Searching key using loops");
        boolean res = DoubleNode.loopSearch(dHead, 25);
        if (res == true) {
            System.out.println("Found key!");
        } else {
            System.out.println("key not found!");
        }

        System.out.println("Searching key using recursion");
        res = DoubleNode.recSearch(dHead, 100);
        if (res == true) {
            System.out.println("Found key!");
        } else {
            System.out.println("key not found!");
        }

        System.out.println("Deleting Node at the begin");
        dHead = DoubleNode.delAtBegin(dHead);
        DoubleNode.display(dHead);

        System.out.println("Deleting Node at the end");
        dHead = DoubleNode.delAtEnd(dHead);
        DoubleNode.display(dHead);

        System.out.println("Deleting Node at the given node");
        dHead = DoubleNode.delAtPos(dHead, 20);
        DoubleNode.display(dHead);

        System.out.println("Deleting the node before the given node");
        dHead = DoubleNode.delBefNode(dHead, 30);
        DoubleNode.display(dHead);

        System.out.println("Deleting the node after the given node");
        dHead = DoubleNode.delAftNode(dHead, 10);
        DoubleNode.display(dHead);

    }   
}
