class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class LinArrQue  {
    int[] arr;
    int front;
    int rear;
    int size;
    int cap;

    LinArrQue(int[] arr, int cap) {
        this.arr = arr;
        this.cap = cap;
        front = 0;
        rear = -1;
        size = 0;
    }
    
    void display() {
        System.out.print("{");
        for (int i = front; i <= rear; i++) {
            if (i < rear){
                System.out.print(arr[i] + ", ");
            }
            else {
                System.out.println(arr[i] + "}");
            }
        }
    }

    int getSize() { return size; }

    int getFront() { return arr[front]; }

    int getRear() {  return arr[rear]; }

    void push(int data) {
        rear++;
        arr[rear] = data;
        size++;
    }

    int pop() {
        int temp = arr[front];
        for (int i = front; i < rear; i++) {
            arr[i] = arr[i+1];
        }
        rear--;
        size--;
        return temp;
    }

    boolean isEmpty() {
        if (rear < front) {
            return true;
        } else {
            return false;
        }
    }

    boolean isFull() {
        if (size == cap) {
            return true;
        } else {
            return false;
        }
    }
}

class CirArrQue {
    int[] arr;
    int front;
    int rear;
    int size;
    int cap;

    CirArrQue(int[] arr, int cap) {
        this.arr = arr;
        this.cap = cap;
        front = 0;
        size = 0;
    }

    void display() {
        System.out.print("{");
        for (int i = front; i < size; i++) {
            if (i < size - 1){
                System.out.print(arr[i] + ", ");
            }
            else {
                System.out.println(arr[i] + "}");
            }
        }

    }

    public int getSize() { return size; }

    public int getFront() { return arr[front]; }

    public int getRear() { return arr[rear]; }
    
    void push(int data) {
        rear = (front + size) % cap;
        size++;
        arr[rear] = data;
    }

    int pop() {
        int temp = arr[front];
        front = (front + 1) % cap;
        size--;
        return temp;
    }

    boolean isEmpty() {
        if (rear < front) {
            return true;
        } else {
            return false;
        }
    }

    boolean isFull() {
        if (size == cap) {
            return true;
        } else {
            return false;
        }
    }

}


class LLQueues {
    Node front;
    int size;

    LLQueues() {
        front = null;
        size = 0;
    }

    void display() {
        Node temp = front;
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

    public int getSize() { return size; }

    public int getFront() { return front.data; }

    public int getRear() {
        Node temp = front;
        while(temp.next != null) {
            temp = temp.next;
        }
        return temp.data;
     }
    
    Node push(Node node) {
        Node temp = front;
        while(temp.next != null) {
            temp = temp.next;
        }
        temp.next = node;    
        size++;    
        return front;
    }

    Node pop() {
        front = front.next;   
        size--;    
        return front;
    }

    boolean isEmpty() {
        if (front.next == null) {
            return true;
        } else {
            return false;
        }
    }

}



public class QueuesDemo {
    public static void main(String[] args) {
        System.out.println("----------Queues Using Linear Array:----------\n");

        int capLin = 5;
        int[] arrLin = new int[capLin];

        LinArrQue queLin = new LinArrQue(arrLin, capLin);
        
        if (queLin.isEmpty() == true) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.println("Queue is not Empty yet!");
        }

        queLin.push(10);
        System.out.println("Queue: ");
        queLin.display(); 
        int size = queLin.getSize();
        System.out.println("Size of Queue: " + size);

        if (queLin.isEmpty() == true) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.println("Queue is not Empty yet!");
        }

        queLin.push(20);
        System.out.println("Queue: ");
        queLin.display(); 
        size = queLin.getSize();
        System.out.println("Size of Queue: " + size);
        
        queLin.push(30);
        System.out.println("Queue: ");
        queLin.display(); 
        size = queLin.getSize();
        System.out.println("Size of Queue: " + size);
        
        queLin.push(40);
        System.out.println("Queue: ");
        queLin.display(); 
        size = queLin.getSize();
        System.out.println("Size of Queue: " + size);
        
        queLin.push(50);
        System.out.println("Queue: ");
        queLin.display(); 
        size = queLin.getSize();
        System.out.println("Size of Queue: " + size);

        if (queLin.isFull() == true) {
            System.out.println("Queue is Full!");
        } else {
            System.out.println("Queue is not Full yet!");
        }

        int pop = queLin.pop();
        System.out.println("Pop element: " + pop);
        System.out.println("Queue: ");
        queLin.display(); 

        if (queLin.isFull() == true) {
            System.out.println("Queue is Full!");
        } else {
            System.out.println("Queue is not Full yet!");
        }

        System.out.println("\n----------Queues Using Circular Array:----------\n");

        int capCir = 5;
        int[] arrCir = new int[capCir];

        CirArrQue queCir = new CirArrQue(arrCir, capCir); 
        
        if (queCir.isEmpty() == true) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.println("Queue is not Empty yet!");
        }

        queCir.push(10);
        System.out.println("Queue: ");
        queCir.display(); 
        size = queCir.getSize();
        System.out.println("Size of Queue: " + size);

        if (queCir.isEmpty() == true) {
            System.out.println("Queue is Empty!");
        } else {
            System.out.println("Queue is not Empty yet!");
        }

        queCir.push(20);
        System.out.println("Queue: ");
        queCir.display(); 
        size = queCir.getSize();
        System.out.println("Size of Queue: " + size);
       
        queCir.push(30);
        System.out.println("Queue: ");
        queCir.display(); 
        size = queCir.getSize();
        System.out.println("Size of Queue: " + size);
       
        queCir.push(40);
        System.out.println("Queue: ");
        queCir.display(); 
        size = queCir.getSize();
        System.out.println("Size of Queue: " + size);
       
        queCir.push(50);
        System.out.println("Queue: ");
        queCir.display(); 
        size = queCir.getSize();
        System.out.println("Size of Queue: " + size);

        if (queCir.isFull() == true) {
            System.out.println("Queue is Full!");
        } else {
            System.out.println("Queue is not Full yet!");
        }

        pop = queCir.pop();
        System.out.println("Pop element: " + pop);
        System.out.println("Queue: ");
        queCir.display(); 
        size = queCir.getSize();
        System.out.println("Size of Queue: " + size);

        if (queCir.isFull() == true) {
            System.out.println("Queue is Full!");
        } else {
            System.out.println("Queue is not Full yet!");
        }

        queCir.push(0);
        System.out.println("Queue: ");
        queCir.display(); 
        size = queCir.getSize();
        System.out.println("Size of Queue: " + size);

        System.out.println("\n----------Queues Using Linked List:----------\n");

        // Node front = new Node(10);
        LLQueues queNode = new LLQueues();
        System.out.println("Queue: ");
        queNode.display();




    }
}
