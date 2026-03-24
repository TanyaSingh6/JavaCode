package Queue;


import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;



/*
public class Queue1 {
    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        System.out.println(que.size());
        System.out.println(que.isEmpty());
        //add or push operation in a queue
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);
        System.out.println(que);         //[1, 2, 3, 4, 5]           //we can direct print here
        que.remove();             //1 remove fifo
        System.out.println(que);              //[2, 3, 4, 5]
        que.poll();                  //same as a remove
        System.out.println(que);             //[3, 4, 5]
        System.out.println(que.peek());     //3 -- top answer
        System.out.println(que.size());
        System.out.println(que.isEmpty());

    }
}
//0
//true
//[1, 2, 3, 4, 5]
//[2, 3, 4, 5]
//[3, 4, 5]
//3
//3
//false
*/



/*
public class Queue1{
    static void print(){
        System.out.println(queue);
    }
    static void reversequeue()
    {
        Stack<Integer> stack = new Stack<>();
        while(!queue.isEmpty())
        {
            stack.push(queue.remove());

        }
        while(!stack.isEmpty()){
            queue.add(stack.pop());
        }
    }
    static Queue<Integer> queue;
    public static void main(String[] args){
        queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);
        queue.add(60);
        queue.add(70);
        queue.add(80);
        queue.add(90);
        queue.add(100);
        print();
        System.out.println("reversing the queue");
        reversequeue();
        print();
    }
}
//[10, 20, 30, 40, 50, 60, 70, 80, 90, 100]
//reversing the queue
//[100, 90, 80, 70, 60, 50, 40, 30, 20, 10]
*/



/*
//Print all the elements present in given queue only using add(), remove(), peek(), size() and extra queue
public class Queue1 {
    public static void main(String[] args) {
        Queue<Integer> que = new LinkedList<>();
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);
        Queue<Integer> helper = new LinkedList<>();
        while(que.size() > 0){
            System.out.print(que.peek()+ ",");
            helper.add(que.remove());

        }
        while(helper.size()>0){
            que.add(helper.remove());
        }
    }
}
//1,2,3,4,5,
*/


/*
//Remove elements at even index in a queue(use 0 based indexing)
public class Queue1 {
    static Queue<Integer> que;
    static Queue<Integer> newQue;

    static void removeEven(){
        newQue = new LinkedList<>();
        while(!que.isEmpty())
        {
            que.remove();
            if(!que.isEmpty())
            {
                newQue.add(que.remove());
            }
        }
        que = newQue;
    }
    public static void main(String[] args) {
        que = new LinkedList<>();
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        System.out.println(que);
        removeEven();
        System.out.println(que);
    }
}
//[10, 20, 30, 40, 50]
//[20, 40]
*/



/*
//Array Implementation of Queue
public class Queue1 {
    public static class Que {
        int f = -1;
        int r = -1;
        int size = 0;
        int[] arr = new int[5];

        public void add(int val) {
            if (r == arr.length - 1) {
                // Check overflow condition
                System.out.println("Queue is full");
                return;
            }
            if (f == -1) {
                f = 0;
            }
            arr[++r] = val;
            size++;
        }

        public int remove() {
            // Check underflow condition
            if (size == 0) {
                System.out.println("Queue is Empty");
                return -1;
            }
            int val = arr[f];
            f++;
            size--;
            if (size == 0) { // Reset queue when empty
                f = -1;
                r = -1;
            }
            return val;
        }

        public int peek() {
            if (size == 0) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[f];
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void display() {
            if (size == 0) {
                System.out.println("Queue is Empty");
            } else {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
        }

        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        Que q = new Que();
        System.out.println(q.isEmpty());
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.display();
        System.out.println(q.remove());
        q.display();
        System.out.println(q.size());
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
    }
}
//true
//1 2 3 4 5
//1
//2 3 4 5
//4
//2
//false
*/



/*
//LinkedList implementation of queue
public class Queue1{
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
            this.next = null;

        }
    }
    public static class queueLL{
        Node head = null;
        Node tail = null;
        int size = 0;
        public void add(int x){
            Node temp = new Node(x);
            if (size == 0){
                head = tail = temp;
            }
            else{
                tail.next = temp;
                tail = temp;

            }
            size++;
        }
        public int peek(){
            if(size==0){
                System.out.println("Queue is empty");
                return -1;
            }
            return head.val;
        }
        public int size(){
            return size;
        }
        public int remove(){
            if(size == 0){
                System.out.println("Queue is Empty");
                return -1;
            }
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }
        public boolean isEmpty() {
            if (size == 0)
                return true;
            return false;

        }
        public void display(){
            Node temp = head;
            while(temp != null){
                System.out.println(temp.val+",");
                temp = temp.next;
            }
            System.out.println();

        }
    }

    public static void main(String[] args) {
        queueLL que = new queueLL();
        System.out.println(que.isEmpty());
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        que.display();
        System.out.println(que.remove());
        System.out.println(que.size());
        System.out.println(que.isEmpty());
        System.out.println(que.peek());
    }
}
//true
//        10,                  //10,20,30,40,50,--hona chahiye tha
//        20,
//        30,
//        40,
//        50,
//
//        10
//        4
//        false
//        20
*/



/*
//DEQUE
public class Queue1 {
    static class Node{
        int data;
        Node prev, next;

        Node(int data){
            this.data = data;
            this.prev = this.next = null;

        }
    }
    static class Deque{
        Node front;
        Node rear;
        int size;

        Deque(){
            front = rear = null;
            size = 0;
        }
        boolean isEmpty(){
            if(size == 0)
                return true;
            return false;
        }
        int size(){
            return size;
        }
        void insertFront(int data){
            Node newNode = new Node(data);
            if(front == null){
                //deque is Empty
                rear = front = newNode;

            }
            else{
                newNode.next = front;
                front.prev = newNode;
                front = newNode;
            }
            size++;
        }

        void insertRear(int data){
            Node newNode = new Node(data);
            if(rear == null){
                //deque is Empty
                front = rear = newNode;
            }
            else{
                newNode.prev = rear;
                rear.next = newNode;
                rear = newNode;

            }
            size++;
        }
        void deleteFront(){
            //check underflow condition
            if(size == 0){
                System.out.println("underflow");
            }
            else{
                Node temp = front;
                front = front.next;

                if(front == null)
                    rear = null;
                else
                    front.prev = null;
                size--;
            }
        }
        void deleteRear(){
            if(size == 0){
                System.out.println("Queue is Empty, underflow");
            }
            else{
                Node tenp = rear;
                rear =rear.prev;
                if(rear == null){
                    front = null;
                }
                else{
                    rear.next = null;
                }
                size--;
            }
        }
        int getFront(){
            if(size == 0){
                System.out.println("UnderFlow");
                return -1;
            }
            return front.data;
        }
        int getRear(){
            if(size == 0){
                System.out.println();
                return -1;
            }
            return rear.data;
        }

    }
    public static void main(String[] args) {
        Deque dq = new Deque();
        System.out.println(dq.isEmpty());
        System.out.println("Inserting 5 at rear end");
        dq.insertRear(5);
        System.out.println("Inserting 5 at rear end");
        dq.insertRear(10);
        System.out.println("Rear end element" + dq.getRear());
        dq.deleteRear();
        System.out.println("Rear end element" + dq.getRear());
        System.out.println("Inserting 15 at front");
        dq.insertFront(15);
        System.out.println("Front end element " + dq.getFront());
        System.out.println("Size of Dequq is "+dq.size());
        dq.deleteFront();
        System.out.println("Front end element is " + dq.getFront());
        System.out.println(dq.isEmpty());
    }
}
//true
//Inserting 5 at rear end
//Inserting 5 at rear end
//Rear end element10
//Rear end element5
//Inserting 15 at front
//Front end element 15
//Size of Dequq is 2
//Front end element is 5
//false
*/



/*
// CIRCULAR DEQUE
public class Queue1 {
    public static class Cqa {
        int front = -1;
        int rear = -1;
        int size = 0;
        int[] arr = new int[5];

        public void add(int val) {
            if (size == arr.length) {
                System.out.println("Array is full");
                return;
            }
            if (size == 0) {
                front = rear = 0;
            } else if (rear < arr.length - 1) { // Normal case
                rear++;
            } else if (rear == arr.length - 1) { // Circular wrap condition
                rear = 0;
            }
            arr[rear] = val;
            size++;
        }

        public int remove() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }
            int val = arr[front];
            if (front == arr.length - 1) {
                front = 0;
            } else {
                front++;
            }
            size--;
            return val;
        }

        public int peek() {
            if (size == 0) {
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[front];
        }

        public void display() {
            if (size == 0) {
                System.out.println("Queue is Empty");
                return;
            }
            System.out.print("Queue elements: ");
            if (front <= rear) {
                for (int i = front; i <= rear; i++) {
                    System.out.print(arr[i] + (i == rear ? "" : ", "));
                }
            } else {
                for (int i = front; i < arr.length; i++) {
                    System.out.print(arr[i] + ", ");
                }
                for (int i = 0; i <= rear; i++) {
                    System.out.print(arr[i] + (i == rear ? "" : ", "));
                }
            }
            System.out.println();
        }
        public int size(){
            return size;
        }

        public boolean isEmpty() {
            return size == 0;
        }
    }

    public static void main(String[] args) {
        Cqa q = new Cqa();
        System.out.println(q.isEmpty());
        q.display(); // Should print "Queue is Empty"
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.display(); // Expected: 10, 20, 30, 40, 50

        q.remove();
        q.remove();
        q.display(); // Expected: 30, 40, 50

        q.add(60);
        q.add(70); // Testing circular behavior
        q.display(); // Expected: 30, 40, 50, 60, 70
        System.out.println(q.remove());
        System.out.println(q.size());
    }
}
//Queue is Empty
//Queue elements: 10, 20, 30, 40, 50
//Queue elements: 30, 40, 50
//Queue elements: 30, 40, 50, 60, 70
*/










