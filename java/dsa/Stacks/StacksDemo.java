class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class ArrayStacks {
    int [] arr;
    int cap;
    int top;
    int size;
    
    ArrayStacks(int[] arr, int cap) {
        this.arr = arr;
        this.cap = cap;
        top = -1;
        size = 0;
    }

    void  display() {
        System.out.print("{");
        for (int i = 0; i <= top; i++) {
            if (i < top){
                System.out.print(arr[i] + ", ");
            }
            else {
                System.out.println(arr[i] + "}");
            }
        }
    }

    int getSize() { return size; }

    void push(int data) {
        top++;
        arr[top] = data;
        size++;
    }

    int pop() {
        int temp = arr[top];
        for (int i = 0; i < top; i++) {
            arr[i] = arr[i+1];
        }
        top--;
        size--;
        return temp;
    }
    int peek() {
        return arr[top];
    }
        
    boolean isFull() {
        if (top == cap - 1) {
            return true;
        } else {
            return false;
        }
    }

    boolean isEmpty() {
        if (top <= 0) {
            return true;
        } else {
            return false;
        }
    }
}

class LLStacks {
    Node top;
    int size;
        
    LLStacks() {
        top = null;
        size = 0;
    }

    void display() {
        Node temp = top;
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
    
    int getSize() { return size; }

    Node push(Node node) {
        node.next = top;
        top = node;
        size++;
        return top;
    }

    int pop() {
        Node temp = top;
        top = top.next;
        size--;
        return temp.data;
    }

    boolean isEmpty() {
        if (top == null) {
            return true;
        } else {
            return false;
        }
    }
}

public class StacksDemo {
    public static void main(String[] args) {
        {System.out.println("\n----------Stacks Using Array:----------\n");

        int cap = 5;
        int[] arr = new int[cap];
        ArrayStacks stk = new ArrayStacks(arr, cap);

        if (stk.isEmpty() == true) {
            System.out.println("Stack is Empty!");
        } else {
            System.out.println("Stack is not Empty yet!");
        }

        int size = stk.getSize();
        System.out.println("Size of stack: " + size);

        stk.push(10);
        System.out.println("Stack");
        stk.display();
        size = stk.getSize();
        System.out.println("Size of stack: " + size);
        stk.push(20);
        System.out.println("Stack");
        stk.display();
        size = stk.getSize();
        System.out.println("Size of stack: " + size);
        stk.push(30);
        System.out.println("Stack");
        stk.display();
        size = stk.getSize();
        System.out.println("Size of stack: " + size);
        stk.push(40);
        System.out.println("Stack");
        stk.display();
        size = stk.getSize();
        System.out.println("Size of stack: " + size);
        stk.push(50);
        System.out.println("Stack");
        stk.display();
        size = stk.getSize();
        System.out.println("Size of stack: " + size);
        
        int data = stk.peek();
        System.out.println("peek: " + data);
        System.out.println("Stack");
        stk.display();
        
        if (stk.isEmpty() == true) {
            System.out.println("Stack is Empty!");
        } else {
            System.out.println("Stack is not Empty yet!");
        }
        
        if (stk.isFull() == true) {
            System.out.println("Stack is Full!");
        } else {
            System.out.println("Stack is not Full yet!");
        }

        int pop = stk.pop();
        System.out.println("pop: " + pop);
        stk.display();
        size = stk.getSize();
        System.out.println("Size of stack: " + size);

        if (stk.isFull() == true) {
            System.out.println("Stack is Full!");
        } else {
            System.out.println("Stack is not Full yet!");
        }}

        System.out.println("\n----------Stacks Using Linked List:----------\n");

        Node top = new Node(10);
        LLStacks stkNode = new LLStacks();
        System.out.print("Stack: ");
        stkNode.display();

        if (stkNode.isEmpty() == true) {
            System.out.println("Stack is Empty!");
        } else {
            System.out.println("Stack is not Empty!");

        }

        
        stkNode.push(top);
        System.out.print("Stack: ");
        stkNode.display();
        
        Node n = new Node(20);        
        stkNode.push(n);
        System.out.print("Stack: ");
        stkNode.display();
        
        n = new Node(30);
        stkNode.push(n);
        System.out.print("Stack: ");
        stkNode.display();
        
        n = new Node(40);
        stkNode.push(n);
        System.out.print("Stack: ");
        stkNode.display();
        
        n = new Node(50);
        stkNode.push(n);
        System.out.print("Stack: ");
        stkNode.display();

        int pop = stkNode.pop();
        System.out.println("Pop element: " + pop);
        System.out.print("Stack: ");
        stkNode.display();

    }
}
