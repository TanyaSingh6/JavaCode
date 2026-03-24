package Stack;

import javax.management.MBeanAttributeInfo;
import java.util.Arrays;
import java.util.Stack;

/*
public class Stack1 {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();
        System.out.println(st.isEmpty());            //true---> means no element present
        st.push(1);
        st.push(5);
        st.push(10);
        st.push(20);
        System.out.println(st.isEmpty());          //false
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.pop());
        System.out.println(st.size());
        System.out.println(st);
        st.push(10);
        st.push(20);
        // to access first elements inserted in stack
        while(st.size()>1)
        {
            st.pop();
        }
        //size has become 1
        System.out.println(st.peek());

    }
}
//[1, 5, 10, 20]
//20
//20
//3
//[1, 5, 10]
//1
*/




/*  //REVERSE STACK
public class Stack1 {
    public static void main(String[] args) {

        Stack<Integer> st_original = new Stack<>();
        st_original.push(1);
        st_original.push(5);
        st_original.push(10);
        st_original.push(20);
        System.out.println(st_original);

        Stack<Integer> st_reversed = new Stack<>();
        while(!st_original.isEmpty())
        {
//            int element = st_original.pop();
//            st_reversed.push(element);

            st_reversed.push(st_original.pop());

        }
        System.out.println(st_reversed);

    }
}
//[1, 5, 10, 20]
//[20, 10, 5, 1]
*/


/*
//Copy stack into another stack in same order
//Time Complexcity  O(n) + O(n) + O(n)=O(n)
public class Stack1 {
    public static void main(String[] args) {

        Stack<Integer> st_original = new Stack<>();
        st_original.push(1);
        st_original.push(5);
        st_original.push(10);
        st_original.push(20);
        System.out.println(st_original);

        Stack<Integer> st_temp = new Stack<>();
        while(!st_original.isEmpty())
        {
            st_temp.push(st_original.pop());
        }
        System.out.println(st_temp);

        Stack<Integer> st_final = new Stack<>();
        while(!st_temp.isEmpty())
        {

            st_final.push(st_temp.pop());

        }
        System.out.println(st_final);

    }
}
//[1, 5, 10, 20]
//[20, 10, 5, 1]
//[1, 5, 10, 20]
*/


/*
//DISPLAY STACK
public class Stack1 {
    public static void main(String[] args) {

        Stack<Integer> st_original = new Stack<>();
        st_original.push(1);
        st_original.push(5);
        st_original.push(10);
        st_original.push(20);
        System.out.println(st_original);  //2nd ways
        while (!st_original.isEmpty()) {   //1st way---> both have the time complexcity same
            System.out.println(st_original.pop());
        }
    }
}
//[1, 5, 10, 20]
//20
//10
//5
//1
*/



/*
//Push element at bottom/any index
public class Stack1 {
    public static void main(String[] args) {

        Stack<Integer> st_original = new Stack<>();
        st_original.push(1);
        st_original.push(5);
        st_original.push(10);
        st_original.push(20);
        int new_element = 50;
        Stack<Integer> st_temp = new Stack<>();
        while (st_original.size() > 0) {
            st_temp.push(st_original.pop());
        }
        st_original.push(new_element);

        while (st_temp.size() > 0) {
            st_original.push(st_temp.pop());

        }
        System.out.println(st_original);

    }
}
//[50, 1, 5, 10, 20]
*/



/*
public class Stack1 {
    public static void main(String[] args) {

        Stack<Integer> st_original = new Stack<>();
        st_original.push(1);
        st_original.push(5);
        st_original.push(10);
        st_original.push(20);
        int new_element = 50;
        int pos = 2;
        Stack<Integer> st_temp = new Stack<>();
        while (st_original.size() >= pos) {
            st_temp.push(st_original.pop());
        }
        //our position in original stack is empty, so we push new element at that position
        st_original.push(new_element);

        while (st_temp.size() > 0) {
            st_original.push(st_temp.pop());

        }
        System.out.println(st_original);

    }
}
//[1, 50, 5, 10, 20]
*/


/*
//Reverse stack recursively
public class Stack1 {
    public static void displayReverse(Stack<Integer> st)
    {
        if(st.isEmpty())
            return;
        int top = st.pop();
 //       System.out.println(top);
        displayReverse(st);
        System.out.println(top);
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        displayReverse(st);
    }
}
//5
//4
//3
//2
//1
*/


/*
//UNDERFLOW
public class Stack1 {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
        System.out.println(st);
        st.pop();
    }
}
//[1, 2, 3, 4, 5]     //its become empty
//[1, 2, 3, 4]
//[1, 2, 3]
//[1, 2]
//[1]
//[]
//Exception in thread "main" java.util.EmptyStackException
//	at java.base/java.util.Stack.peek(Stack.java:103)
//	at java.base/java.util.Stack.pop(Stack.java:85)
//	at Stack.Stack1.main(Stack1.java:246)
*/


/*
//Array/ArrayList /Implementation
public class Stack1 {
    public static class stack{
        private int[] arr = new int[5];
        private int idx = 0;

        void push(int x)
        {
            if(isFull())
            {
                System.out.println("Stack is full");
                return;
            }
            arr[idx] = x;
            idx++;
        }
        int peek()
        {
            if(idx == 0)
            {
                System.out.println("The stack is empty");
                return -1;
            }
            return arr[idx-1];
        }
        int pop()
        {
            if(isEmpty())
            {
                System.out.println("Stack is empty");
                return -1;
            }
            int top = arr[idx-1];
            arr[idx-1] = 0;
            idx--;
            return top;
        }
        void display()
        {
            for(int i=0; i<=idx-1; i++)
            {
                System.out.println(arr[i]);
            }
        }
        int size()
        {
            return idx;
        }
        boolean isEmpty()
        {
            if(idx==0) return true;
            else return false;
        }
        boolean isFull()
        {
            if(arr.length == idx)
                return true;
            return false;
        }
    }
    public static void main(String[] args) {
        stack st = new stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st.pop());
 //       st.pop();
        System.out.println(st.size());
//        st.pop();
        st.display();  //10   20   30
        System.out.println(st.isEmpty());
        st.push(50);
        st.push(60);
        st.display();
        System.out.println(st.isFull());
        st.push(70);



    }
}
//  40
//4
//40
//3
//10
//20
//30
//false
//10
//20
//30
//50
//60
//true
//Stack is full
*/


/*
//LinkedList Implementation Of Stack
public class Stack1 {
    public static class Node{                                 //constructor call ho jayega
        int val;
        Node next;
        Node(int val){
            this.val = val;
            this.next = null;
        }
    }
    public static class Stack{
        Node head = null;
        int size = 0;
        void push(int x)
        {
            Node temp = new Node(x);
            temp.next = head;                    // current next point head
            head = temp;                          //new head on temp
            size++;
        }
        int size(){
            return size;
        }
        int pop(){                       //first check on pop is empty or not
            if(head==null){
                System.out.println("Stack is empty");
                return -1;
            }
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }
        int peek(){
            if(head == null)
            {
                System.out.println("Stack is empty");
                return -1;
            }
            int x = head.val;
            return x;
        }
        boolean isEmpty(){
            if(size==0)
                return true;
            else return false;
        }

        void display()
        {
            displayRec(head);          //we make head function beacuse we not want head change
        }
        void displayRec(Node h){                 //node h le rha hai
            if(h== null)
                return;
            displayRec(h.next);             //head change contiously
            System.out.println(h.val);

        }

    }
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st.peek());
        System.out.println(st.size());
        System.out.println(st.pop());
        System.out.println(st.size());
        st.display();
    }
}
//40
//4
//40
//3
//10     ----display//20
//30
*/


/*
//Balenced Brackets
//Valid Parenthesis --20
class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<Character>();
        for(char c: s.toCharArray())
        {
            if(c=='(')
                st.push(')');
            else if (c=='{')
                st.push('}');
            else if (c=='[')
                st.push(']');
            else if(st.isEmpty() || st.pop()!=c)
                return false;
        }
        return st.isEmpty();
    }
}
*/


/*
//Remove all adjacent Duplicate in String--1047
class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray())
        {
            if(!st.isEmpty() && st.peek() == c)
                st.pop();
            else
                st.push(c);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty())
            sb.append(st.pop());                   //jab tak empty nhi tab tak stack se element nikalne hai or string builder me append krte jana hai
        return sb.reverse().toString();
    }
}
*/



/*  //greeks  ques find next greater elements
class Solution {
    // Function to find the next greater element for each element of the array.
    public static long[] nextLargerElement(long[] arr, int n) {
        long[] output = new long[n];           //make output
        output[n-1] = -1;
        Stack<Long> st = new Stack<>();      //create stack
        st.push(arr[n-1]);              //push last elements
        for(int i = n-2; i >= 0 ; i--)              //n-2 taken beacause n-1 is already print
        {
            while(!st.isEmpty() && st.peek() <= arr[i])     //stack empty nhi hai or stack ke upar ke elements less than or equal to current elements ke arr[i] ke
                st.pop();           //pop means either stack is empty or consist a grater elements
            output[i] = st.isEmpty() ? -1 : st.peek();    //is output stack not empty then and answer is top most elements
            st.push(arr[i]);                            //after output update int stack push the current elements
        }
        return output;
    }
}                 //TC = O(n)
                  //SC = O(n)   beacause we make a stack of n size
*/


/*
//Previous Greater Elements
public class Stack1{
    public static void main(String[] args) {
        int[] arr = {10, 4, 5, 20, 40 , 12, 30};

        int n = arr.length;
        prevGreater(arr,n);
    }
    public static void prevGreater(int[] arr, int n)
    {
        Stack<Integer> st = new Stack<>();
        st.push(arr[0]);
        System.out.print("-1 ");       //prin arr0 ---`  -1
        for(int i =1;i<n;i++)
        {
            while(!st.isEmpty() && st.peek() <= arr[i])
                st.pop();

            if(st.isEmpty())
                System.out.print("-1 ");
            else
                System.out.print(st.peek() + " ");      //peek element
            st.push(arr[i]);

        }
    }
}
//-1 10 10 -1 -1 40 40
*/


/*
//Stock Span problem
public class Stack1{
    public static void main(String[] args) {
        int price[] = {10, 4, 5,90, 120 , 80};
        int n = price.length;
        int S[] = new int[n];

        calculatorSpace(price, n, S);


        printArray(S);
    }
    static void calculatorSpace(int[] price, int n, int[] S)
    {
        S[0] = 1;
        for(int i = 1; i<n;i++)
        {
            S[1] = 1;
             for(int j = i-1; j>=0 && (price[i] >= price[j]); j--) //price jab tak kam h tab tak hi tiverse krna hai jaise hi greater milta h hm stop ho jayrnge
                S[i]++;
        }

    }
    static void printArray(int[] arr)
    {
        System.out.print(Arrays.toString(arr));
    }
}
//[1, 1, 1, 3, 4, 0]         //1,1,2,4,5,1-correct answer
*/



/*
//2nd way   //Stock span problem   ---> koun kitne der tak bada hai      through stack
class Solution {
    public static int[] calculateSpan(int price[], int n) {
        int[] arr = new int[n];

        Stack<Integer> st = new Stack<>();
        st.push(0);
        for(int i=0 ; i<n ; i++){
            while(!st.isEmpty() && price[i] >= price[st.peek()]) st.pop();
            if(st.isEmpty())
                arr[i] = i+1;
            else
                arr[i] = i- st.peek();
            st.push(i);
        }
        return arr;
    }
}
*/














