package Linkedlist;

/*
class Car{
    int price;
    String name;
    Car(int price, String name){                            //parametrised constructor
        this.price = price;
        this.name = name;
    }
}
public class LinkedList1 {
    public static void main(String[] args) {
        Car c1 = new Car(1200000, "Kia Sonet");
        c1.name = "Kia Sonet";
        c1.price = 1200000;
    }
}
*/


/*
//preficx to infix
import java.util.Stack;
class GfG {

    // Function to return precedence of operators
    int prec(char c) {
        if (c == '^')
            return 3;
        else if (c == '/' || c == '*')
            return 2;
        else if (c == '+' || c == '-')
            return 1;
        else
            return -1;
    }
    // Function to perform infix to postfix conversion
    void infixToPostfix(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // If the scanned character is
            // an operand, add it to the output string.
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9'))
                result.append(c);

                // If the scanned character is
                // an ‘(‘, push it to the stack.
            else if (c == '(')
                st.push('(');

                // If the scanned character is an ‘)’,
                // pop and add to the output string from the stack
                // until an ‘(‘ is encountered.
            else if (c == ')') {
                while (st.peek() != '(') {
                    result.append(st.pop());
                }
                st.pop();
            }

            // If an operator is scanned
            else {
                while (!st.isEmpty() && (prec(c) < prec(st.peek()) ||
                        prec(c) == prec(st.peek()))) {
                    result.append(st.pop());
                }
                st.push(c);
            }
        }

        // Pop all the remaining elements from the stack
        while (!st.isEmpty()) {
            result.append(st.pop());
        }

        System.out.println(result.toString());
    }

    public static void main(String[] args) {
        GfG gfg = new GfG();
        String exp = "a+b*(c^d-e)^(f+g*h)-i";
        gfg.infixToPostfix(exp);
    }
}
*/




/*
// Java program to sort a stack using
// a auxiliary stack.
import java.util.*;

class SortStack
{
    // This function return the sorted stack
    public static Stack<Integer> sortstack(Stack<Integer>
                                                   input)
    {
        Stack<Integer> tmpStack = new Stack<Integer>();
        while(!input.isEmpty())
        {
            // pop out the first element
            int tmp = input.pop();

            // while temporary stack is not empty and
            // top of stack is lesser than temp
            while(!tmpStack.isEmpty() && tmpStack.peek()
                    < tmp)
            {
                // pop from temporary stack and
                // push it to the input stack
                input.push(tmpStack.pop());
            }

            // push temp in temporary of stack
            tmpStack.push(tmp);
        }
        return tmpStack;
    }

    // Driver Code
    public static void main(String args[])
    {
        Stack<Integer> input = new Stack<Integer>();
        input.add(34);
        input.add(3);
        input.add(31);
        input.add(98);
        input.add(92);
        input.add(23);

        // This is the temporary stack
        Stack<Integer> tmpStack=sortstack(input);
        System.out.println("Sorted numbers are:");

        while (!tmpStack.empty())
        {
            System.out.print(tmpStack.pop()+" ");
        }
    }
}
// This code is contributed by Danish Kaleem
*/




/*
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
public class LinkedList1{
    public static void main(String[] args) {
        Node a = new Node(10);
        System.out.println(a);
        Node b = new Node(20);
        System.out.println(b.val);
        Node c = new Node(30);
        System.out.println(c.next);    //val give value   //next give next---null
        Node d = new Node(40);
        System.out.println(d.next);
    }
}
//Linkedlist.Node@6acbcfc0
//20
//null
//null
*/


/*
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
                                          //          this.next = null;   //is aldready in java next is null set
    }
}


public class LinkedList1{
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        a.next = b;                  //a and b linked
        b.next = c;
        c.next = d;
        System.out.println(a);
        System.out.println(b);
        System.out.println(a.next);
        System.out.println(b.next);
        System.out.println(b.val);          //if we break any link then give error we not access all element
        System.out.println(a.next.val);
        System.out.println(a.next.next.next.val);          //give d value --20
    }
}
//Linkedlist.Node@6acbcfc0
//Linkedlist.Node@5f184fc6
//Linkedlist.Node@5f184fc6
//null
//20
//20           ---give b value by--a.next.val
*/



//Displaying a LinkedList
//Shallow copy of node (temp)---> Used to transverse the LinkedList
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
public class LinkedList1 {
    public static void main(String[] args) {
        Node a = new Node(100);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
//        System.out.println(a.val);         //100-ans
//        Node temp = a;        //shallow copy --- means not make a actual new node --through temp can access all value of a
//        temp.val = 12;            //12 --ans
//        System.out.println(a.val);
//        System.out.println(a);
//        System.out.println(temp);
        a.next = b;

        Node temp = a;
        System.out.println(temp.val);    //100---value of a
        temp = temp.next;
        System.out.println(temp.val);     //20----value of b     //by the help it automatic print temp.next value

                                                    //Linkedlist.Node@6acbcfc0  //both are exact address
                                                    //Linkedlist.Node@6acbcfc0


//        Node a = new Node(100);
//        Node temp = new Node(100);   //deep copy---> by the help of new a new object created
//        System.out.println(a);
//        System.out.println(temp);
    }
}
//Linkedlist.Node@6acbcfc0
//Linkedlist.Node@5f184fc6



/*    //Implementation of linked List Class
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
public class LinkedList1 {
    public static void print(Node head){                  //head ko aage kiye ja rhe hai
//        Node temp = a;                        //in  place of a write head
//        for (int i = 1; i <= 6; i++) {

        Node temp = head;
        while(temp!=null){         //if you not know length then print null --jab tak value 10 na ho jaye
            System.out.println(temp.val);
            temp = temp.next;
        }
    }

    //Recursively print
    public static void displayRecursive(Node head){
        if(head==null) return;                      //base case
        System.out.println(head.val);
        displayRecursive(head.next);                //if head.val in down after head.val  --then it print reverse
    }
    //100
    //20
    //30
    //40

    public static void main(String[] args) {
        Node a = new Node(100);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        a.next = b;
        b.next = c;
        c.next = d;
 //       print(a);         //if we pass c then value print from c beause linkedlist not print upper value

        displayRecursive(a);
    }
}
//100
//20
//30
//40
*/


/*
import java.util.ArrayList;*/


/*
//Implementation of linked List Class
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class SLL{            //this is a class  //User Defined data Structure
    Node head;
    Node tail;
    int size;                                //size default value is zero
    void insertAtEnd(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;          //base case
        else{
            tail.next = temp;
            tail = temp;                              //assume your linklist already created
        }
        size++;
    }
    void display(){
        Node temp = head;
        while(temp!=null){         //if you not know length then print null --jab tak value 10 na ho jaye
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    void size(){
        System.out.println("Lenght of Linked List is:"+size);
    }
}
public class LinkedList1 {
    public static void main(String[] args) {
        SLL list = new SLL();             //a new vecant linklist created
        System.out.println(list.size);
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.size();
        list.insertAtEnd(30);
        System.out.println(list.size);
        list.insertAtEnd(40);
        list.display();
        list.insertAtEnd(24);
        list.display();
    }
}

//0
//Lenght of Linked List is:2
//3
//10 20 30 40
//10 20 30 40 24
*/



/*
//Insert At Head And Time And Space Complexities Of Methods
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class SLL{            //this is a class  //User Defined data Structure
    private Node head;
    private Node tail;
    private int size;                                //size default value is zero
    void insertAtTail(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;          //base case
        else{
            temp.next = head;
            tail = temp;                              //assume your linklist already created
        }
        size++;
    }
    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;          //base case
        else{
            temp.next = head;
            head = temp;                              //assume your linklist already created
        }
        size++;
    }
    void display(){
        Node temp = head;
        while(temp!=null){         //if you not know length then print null --jab tak value 10 na ho jaye
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    void size(){
        System.out.println("Lenght of Linked List is:"+size);
    }
}
public class LinkedList1 {
    public static void main(String[] args) {
        SLL list = new SLL();             //a new vecant linklist created
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);

        list.display();

        list.insertAtTail(40);
        list.display();
        list.insertAtHead(50);
        list.display();
     //   System.out.println(list.head.val);           //50 <--- head value  if private then its not access
    }
}
*/



/*
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class SLL{            //this is a class  //User Defined data Structure
    private Node head;
 //   private Node tail;
    private int size;
//    Node head;
    Node tail;
//    int size;
//    private int size;                                //size default value is zero
    void insertAtTail(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;          //base case
        else{
            temp.next = head;
            tail = temp;                              //assume your linklist already created
        }
        size++;
    }
    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;          //base case
        else{
            temp.next = head;
            head = temp;                              //assume your linklist already created
        }
        size++;
    }
    void insert(int idx, int val){                  //list.insert(3,80)----> 3 is idx , 80 --->val
        if(idx==0){
            insertAtHead(val);
            return;
        }
        if(idx==size){
            insertAtTail(val);
            return;
        }
        if(idx>size || idx<0){          //as a base condition or base condition78732+
            System.out.println("Invalid Index!");
            return;
        }
        Node temp = new Node(val);
        Node x = head;                 //put at the head of the LinkList
        for(int i=1; i<=idx-1;i++){
            x = x.next;           //forward th ex
        }
        //insertion
        temp.next = x.next;
        x.next = temp;
        size++;
    }
    int get(int idx) throws Error{                    //jis function me exception--error dena hai write method ke baad throws Exception
        if(idx==size-1) return tail.val;
        if(idx>=size || idx<0){
      //      System.out.println("Invalid Index!");
            throw new Error("Invalid Index");        //ans write the message which we have to print
        //    return -1;          //-1 because int deta type
        }
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;          //tc = o(n) in array o(1)
        }
        return temp.val;
    }
    void set (int idx, int val) throws Error{                    //jis function me exception--error dena hai write method ke baad throws Exception
        if(idx==size-1) tail.val = val;
        if(idx>=size || idx<0){
            //      System.out.println("Invalid Index!");
            throw new Error("Invalid Index");        //ans write the message which we have to print
            //    return -1;          //-1 because int deta type
        }
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;

        }
        temp.val = val;    //at last temp ke value pr apna value de denge
    }
    void deleteAtHead() throws Error {                               //if head phale se hi null hai to kuch delete to ho nhi skta then you throws exception
        if(head==null) throw new Error("List is Empty");
        head = head.next;
        size--;
    }
    void delete(int idx) throws Error {                               //if head phale se hi null hai to kuch delete to ho nhi skta then you throws exception
        if(idx==0){
            deleteAtHead();
            return;
        }
        if(head==null) throw new Error("List is Empty");
        if(idx<0 || idx>=size)                     //idx wroong
            throw new Error("Invalid Index");
        Node temp = head;
        for(int i=1;i<=idx-1;i++){
            temp = temp.next;
        }
        if(temp.next==tail) tail = temp;
        temp.next = temp.next.next;
        size--;
    }
    void display(){
        Node temp = head;        //let node temp = index
        while(temp!=null){         //if you not know length then print null --jab tak value 10 na ho jaye
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    void size(){
        System.out.println("Size : "+size);
    }
}
public class LinkedList1 {
    public static void main(String[] args) {        //apne main function me bhi error throws error de skte hai
        SLL list = new SLL();             //a new vecant linklist created
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.display();
        list.insertAtTail(40);
        list.display();
        list.insertAtHead(50);
        list.display();
//        list.insert(2, 100);
//        list.display();

        list.insert(4,80);
        list.display();

        list.insert(10,23);
        list.display();

        System.out.println(list.get(3));
        System.out.println(list.get(5));
 //       System.out.println(list.get(-1));

        System.out.println(list.get(3));
        list.display();
        list.set(2,90);                //means second pr 90 change karo
        list.display();
        list.deleteAtHead();
        list.display();
        list.size();                                //Size:5
        list.delete(2);                 //10 90 80 40
        list.display();
        list.size();                        //Size : 4
        list.delete(3);
        list.display();
        list.size();
        System.out.println(list.tail.val);
    }
}
//10    --some error
//10
//50 10
//50 10 100


//The correct answer is
//10 20 30
//10 20 30 40
//50 10 20 30 40
//50 10 28 30 80 40
//Invalid Index!
//50 10 20 30 80 40
//30
//50 10 20 30 80 40
//50 10 90 30 80 40
//10 90 30 80 40
//Size : 5
//10 90 80 40
//Size : 4
//10 90 80
//Size : 3
*/







/*
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
public class LinkedList1{
    public static void main(String[] args) {
        Node a = new Node(10);
        System.out.println(a);
        Node b = new Node(20);
        System.out.println(b.val);
        Node c = new Node(30);
        System.out.println(c.next);    //val give value   //next give next---null
        Node d = new Node(40);
        System.out.println(d.next);
    }
}   */



/*
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class SLL {            //this is a class  //User Defined data Structure
    private Node head;
    private Node tail;
    int size;                                          //size maintain so that in O(1) complexcity we find it.

    void insertAtEnd(int val){
        Node temp = new Node(val);                 //first create a new node temp whose value is 10
        if(head==null) head = tail = temp;      //base case
        else{
            tail.next =temp;
            tail = temp;           //tail arrow on temp
        }
        size++;
    }
    void insert(int idx, int val){
        if(idx==0){
            insertAtHead(val);
            return;         //return taki niche ki line chalaye hi na   ansd size increased in function
        }
        if(idx==size){
            insertAtEnd(val);
            return;
        }
        if(idx>size || idx<0){
            System.out.println("Invalid Index!");
        }
        Node temp = new Node(val);
        Node x = head;              //create a node and put on the head
        for(int i=1;i<idx-1;i++){   //is node ko teverse karao till idx-1
            x = x.next;
        }
        //insertion
        temp.next = x.next;
        x.next = temp;

        size++;
    }
    int get(int idx) throws Error{                    //jis function me exception--error dena hai write method ke baad throws Exception
        if(idx==size-1) return tail.val;
        if(idx>=size || idx<0){
            //      System.out.println("Invalid Index!");  return -1;
            throw new Error("Invalid Index"); //|  //now error come by us and we print mesassge also     //ans write the message which we have to print
         //       return -1;    // |      //-1 because int deta type
        }
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;

        }
        return temp.val;   //jaha bhi tamp aaya uska value return kr denge
    }
    void set (int idx, int val) throws Error{                    //jis function me exception--error dena hai write method ke baad throws Exception
        if(idx==size-1) tail.val = val; //  tail.val is tail valur and other val is different
        if(idx>=size || idx<0){
            //      System.out.println("Invalid Index!");
            throw new Error("Invalid Index");        //ans write the message which we have to print
            //    return -1;          //-1 because int deta type
        }
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;

        }
        temp.val = val;    //at last temp ke value pr apna value de denge
    }
    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;
        else{                        //base case //head--> arrow come on temp    //private not access directly but method acces this methosd access
            temp.next = head;
            head = temp;
        }
    }
    void deleteAtHead() throws Error {                               //if head phale se hi null hai to kuch delete to ho nhi skta then you throws exception
        if(head==null) throw new Error("List is Empty");
        head = head.next;
        size--;
    }
    void delete(int idx) throws Error {                               //if head phale se hi null hai to kuch delete to ho nhi skta then you throws exception
        if(idx==0){
            deleteAtHead();
            return;
        }
        if(head==null) throw new Error("List is Empty");
        if(idx<0 || idx>=size)                     //idx wrong
            throw new Error("Invalid Index");
        Node temp = head;   //hrad pr temp rakho
        for(int i=1;i<=idx-1;i++){
            temp = temp.next;
        }
        if(temp.next==tail) tail = temp;     //before delete check that is temp.next==tail
        temp.next = temp.next.next;     //during delete node tail not private
        size--;
    }

        void display(){
        Node temp = head;        //let node temp = index
        while(temp!=null){         //if you not know length then print null --jab tak value 10 na ho jaye
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    void size(){
        System.out.println("Size : "+size);
    }

}
public class LinkedList1 {
    public static void main(String[] args) {
        SLL list = new SLL();
        list.size();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(50);
        list.insertAtEnd(60);
        list.display();
        list.insertAtEnd(24);
        list.insertAtHead(70);
        list.insert(4,80);
        list.display();
        list.insert(10,23);
        list.display();
        list.insert(10,23);   //invalid index  set and get both time complexity  TC =O(n)  SP= O(1)
        list.display();
        System.out.println(list.get(3));
  //      System.out.println(list.get(-1));
        list.display();
        list.set(2,90);
        list.display();
        list.delete(2);
        list.display();
  //      list.delete(9);
 //       list.display();

        System.out.println(list.size);               //give  size
        list.size();
        list.display();

//        System.out.println(list.head.val);   head is private show we not directly access head so head no one directly change
    }
}
//Size : 0
//10 20 30 40 50 60
//70 10 20 80 30 40 50 60 24
//Invalid Index!
//70 10 20 80 30 40 50 60 24 23
//Invalid Index!
//70 10 20 80 30 40 50 60 24 23 23
//80
//70 10 20 80 30 40 50 60 24 23 23
//70 10 90 80 30 40 50 60 24 23 23
//70 10 80 30 40 50 60 24 23 23
//9
//Size : 9
//70 10 80 30 40 50 60 24 23 23
*/


















