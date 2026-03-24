package Stack;


/*   //First Missing Position
class Solution {
    public void swap(int i, int j, int[]nums){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public int firstMissingPositive(int[] arr) {
        int n = arr.length;
        int i = 0;
        while(i<n){
            int ele = arr[i];    //ele will be placed at ele-1 idx
            if(ele<=0 || ele==i+1 || ele>n || ele==arr[ele-1]) i++;
            else swap(i,ele-1,arr);
        }
        for(i=0;i<n;i++){                  //TC = O(N)
            if(arr[i]!=i+1) return i+1;
        }
        return i+1;


    }
}  */
//Example 1:
//
//Input: nums = [1,2,0]
//Output: 3
//Explanation: The numbers in the range [1,2] are all in the array.
//Example 2:
//
//Input: nums = [3,4,-1,1]
//Output: 2
//Explanation: 1 is in the array but 2 is missing.





//Number if visible people in the quene
/*
class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()] <= heights[i])  //stack top height current
            {
                res[st.peek()]++;
                st.pop();
            }
            if(!st.isEmpty())
            {
                res[st.peek()]++;
            }
            st.push(i);       //push current element
        }
        return res;
    }
}
*/
//Input: heights = [10,6,8,5,11,9]
//Output: [3,1,2,1,1,0]
//Explanation:
//Person 0 can see person 1, 2, and 4.
//Person 1 can see person 2.
//Person 2 can see person 3 and 4.
//Person 3 can see person 4.
//Person 4 can see person 5.
//Person 5 can see no one since nobody is to the right of them.
//Example 2:
//
//Input: heights = [5,1,2,3,10]
//Output: [4,1,1,1,0]





//Min Stack
/*
class MinStack {
    //in one stack
    int min;
    Stack<Integer> st;
    public MinStack() {
        min = Integer.MAX_VALUE;
        st = new Stack<>();

    }

    public void push(int val) {
        if(val <= min)
        {
            st.push(min);
            min = val;
        }
        st.push(val);

    }

    public void pop() {
        if(st.pop() == min)
            min = st.pop();
    }

    public int top() {
        return st.peek();
    }

    public int getMin() {
        return min;
    }
} */
//Input
//["MinStack","push","push","push","getMin","pop","top","getMin"]
//[[],[-2],[0],[-3],[],[],[],[]]
//
//Output
//[null,null,null,null,-3,null,0,-2]
//
//Explanation
//MinStack minStack = new MinStack();
//minStack.push(-2);
//minStack.push(0);
//minStack.push(-3);
//minStack.getMin(); // return -3
//minStack.pop();
//minStack.top();    // return 0
//minStack.getMin(); // return -2



//Validate Stack Sequence
/*
class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> st = new Stack<>();
        int j=0;    //pointer for popped array
        for(int val : pushed)
        {
            st.push(val);
            while(!st.isEmpty() && st.peek() == popped[j])
            {
                st.pop();
                j++;
            }
        }
        return st.isEmpty();
    }
}
*/
//Input: pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
//Output: true
//Explanation: We might do the following sequence:
//push(1), push(2), push(3), push(4),
//pop() -> 4,
//push(5),
//pop() -> 5, pop() -> 3, pop() -> 2, pop() -> 1
//Example 2:
//
//Input: pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
//Output: false
//Explanation: 1 cannot be popped before 2.





//Decode String
/*
class Solution {
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch : s.toCharArray())
        {
            if(ch != ']')
                st.push(ch);
            else{
                //get the substring
                StringBuilder sb = new StringBuilder();
                while(st.peek() != '[')
                {
                    sb.append(st.pop());
                }
                //remove '['
                st.pop();
                //now get the number
                int k = 0;
                int base = 1;

                while(!st.isEmpty() && Character.isDigit(st.peek()))  //pop till you find character digit
                {
                    k = (st.pop() - '0') * base + k;
                    base = base * 10;
                }
                while(k-- > 0)
                {
                    for(int i = sb.length()-1; i >=0; i--)
                    {
                        st.push(sb.charAt(i));
                    }
                }
            }
        }
        char[] result = new char[st.size()];
        for(int i = st.size()-1;i>=0;i--){
            result[i] = st.pop();             //start from down
        }
        return new String(result);
    }
}
*/
//Example 1:
//
//Input: s = "3[a]2[bc]"
//Output: "aaabcbc"
//Example 2:
//
//Input: s = "3[a2[c]]"
//Output: "accaccacc"
//Example 3:
//
//Input: s = "2[abc]3[cd]ef"
//Output: "abcabccdcdcdef"



/*
//  Palindrome Linked List
class Solution {
    public boolean isPalindrome(ListNode head) {
        Stack<ListNode> reverse = new Stack<ListNode>();
        ListNode dummy = head;
        while(dummy != null)
        {
            reverse.push(dummy);
            dummy = dummy.next;
        }

        //match list with reverse which is stored in stack
        while(head != null && !reverse.isEmpty())
        {
            if(reverse.pop().val != head.val)
                return false;
            else
            {
                head = head.next;
            }
        }
        return true;
    }
}
//Input: head = [1,2,2,1]
//Output: true
//Example 2:
//Input: head = [1,2]
//Output: false
*/



/*
import java.util.Stack;

public class Stack2 {
    public static void main(String[] args) {
        String str = "9-5+3*4/6";
        System.out.println(str);
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            int ascii = (int)ch;

            if(ascii >= 48 && ascii <= 57)  //Character is a number   //like 1 ascii is 49
                val.push(ascii - 48);
            else if(op.size() == 0) op.push(ch);
            else{
                if(ch == '+' || ch == '-'){
                    // we will always have to do the operation
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if(op.peek() == '-') val.push(v1-v2);
                    if(op.peek() == '+') val.push(v1+v2);
                    if(op.peek() == '*') val.push(v1*v2);
                    if(op.peek() == '/') val.push(v1/v2);
                    op.pop();
                    op.push(ch);    //now we can push current character
                }
                else if(ch == '*' || ch == '/')
                {
                    if(op.peek() == '*' || op.peek() == '/') {
                        int v2 = val.pop();
                        int v1 = val.pop();
                        if (op.peek() == '*') val.push(v1 * v2);
                        if (op.peek() == '/') val.push(v1 / v2);
                        op.pop();
                        op.push(ch);
                    }
                    else op.push(ch);
                }
            }
        }
        while(val.size()>1){
            int v2 = val.pop();
            int v1 = val.pop();
            if(op.peek() == '-') val.push(v1-v2);
            if(op.peek() == '+') val.push(v1+v2);
            if(op.peek() == '*') val.push(v1*v2);
            if(op.peek() == '/') val.push(v1/v2);
            op.pop();
        }
        System.out.println(val.peek());
    }
}
//9-5+3*4/6
//6
*/




/*
import java.util.Stack;

public class Stack2 {
    public static void main(String[] args) {
        String str = "9-(5+3)*4/6";
        System.out.println(str);
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            int ascii = (int)ch;

            if(ascii >= 48 && ascii <= 57)  //Character is a number   //like 1 ascii is 49
                val.push(ascii - 48);
            else if(op.size() == 0 || ch =='(' || op.peek() == '(') op.push(ch);
            else if(ch == ')')
            {
                while(op.peek() != '(')
                {
                    //do the operation
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if(op.peek() == '-') val.push(v1-v2);
                    if(op.peek() == '+') val.push(v1+v2);
                    if(op.peek() == '*') val.push(v1*v2);
                    if(op.peek() == '/') val.push(v1/v2);
                    op.pop();
                }
                op.pop();
            }
            else{
                if(ch == '+' || ch == '-'){
                    // we will always have to do the operation
                    int v2 = val.pop();
                    int v1 = val.pop();
                    if(op.peek() == '-') val.push(v1-v2);
                    if(op.peek() == '+') val.push(v1+v2);
                    if(op.peek() == '*') val.push(v1*v2);
                    if(op.peek() == '/') val.push(v1/v2);
                    op.pop();
                    op.push(ch);    //now we can push current character
                }
                else if(ch == '*' || ch == '/')
                {
                    if(op.peek() == '*' || op.peek() == '/') {
                        int v2 = val.pop();
                        int v1 = val.pop();
                        if (op.peek() == '*') val.push(v1 * v2);
                        if (op.peek() == '/') val.push(v1 / v2);
                        op.pop();
                        op.push(ch);
                    }
                    else op.push(ch);
                }
            }
        }
        while(val.size()>1){
            int v2 = val.pop();
            int v1 = val.pop();
            if(op.peek() == '-') val.push(v1-v2);
            if(op.peek() == '+') val.push(v1+v2);
            if(op.peek() == '*') val.push(v1*v2);
            if(op.peek() == '/') val.push(v1/v2);
            op.pop();
        }
        System.out.println(val.peek());
    }
}
//9-(5+3)*4/6
//4
*/



/*   //IN infix operator between and in prefix operator come first and in postfix operator comes baad me
import java.util.Stack;
//Prefix Expression
public class Stack2 {
    public static void main(String[] args) {
        String str = "8-(5+3)*(4/6)";
        System.out.println(str);
        Stack<String> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            int ascii = (int)ch;

            if(ascii >= 48 && ascii <= 57)       //character is a number
            {
                String s = ""+ch;
                val.push(s);
            }
            else if(op.size() == 0 || ch == '(' || op.peek() == '(')
                op.push(ch);
            else if (ch == ')')
            {
                while(op.peek() != '(')
                {
                    //do the operation
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = o + v1 + v2 ;
                    val.push(t);
                }
                op.pop();   //remove the opening brackets

            }
            else
            {
                if(ch == '+' || ch == '-')
                {
                    //do the operations always
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = o+v1 + v2 ;
                    val.push(t);
                    op.push(ch);
                }
                else if(ch == '*' || ch == '/')
                {
                    if(op.peek() == '*' || op.peek() == '/')
                    {
                        String v2 = val.pop();
                        String v1 = val.pop();
                        char o = op.pop();
                        String t = o + v1 + v2 ;
                        val.push(t);
                        op.push(ch);
                    }
                    else op.push(ch);    //is not *  and / then push the current ch

                }
            }
        }
        while(val.size()>1)
        {
            String v2 = val.pop();
            String v1 = val.pop();
            char o = op.pop();
            String t = o + v1 + v2;
            val.push(t);
        }
        System.out.println(val.peek());
    }
}    */
//8-(5+3)*(4/6)
//-8*+53/46



/*
import java.util.Stack;
//Prefix Expression
public class Stack2 {
    public static void main(String[] args) {
        String str = "8-(5+3)*(4/6)";
        System.out.println(str);
        Stack<String> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            int ascii = (int)ch;

            if(ascii >= 48 && ascii <= 57)       //character is a number
            {
                String s = ""+ch;
                val.push(s);
            }
            else if(op.size() == 0 || ch == '(' || op.peek() == '(')
                op.push(ch);
            else if (ch == ')')
            {
                while(op.peek() != '(')
                {
                    //do the operation
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = v1 + v2 + o;
                    val.push(t);
                }
                op.pop();   //remove the opening brackets

            }
            else
            {
                if(ch == '+' || ch == '-')
                {
                    //do the operations always
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = o+v1 + v2 ;
                    val.push(t);
                    op.push(ch);
                }
                else if(ch == '*' || ch == '/')
                {
                    if(op.peek() == '*' || op.peek() == '/')
                    {
                        String v2 = val.pop();
                        String v1 = val.pop();
                        char o = op.pop();
                        String t = v1 + v2 + o ;
                        val.push(t);
                        op.push(ch);
                    }
                    else op.push(ch);    //is not *  and / then push the current ch

                }
            }
        }
        while(val.size()>1)
        {
            String v2 = val.pop();
            String v1 = val.pop();
            char o = op.pop();
            String t = v1 + v2 + o;
            val.push(t);
        }
        System.out.println(val.peek());
    }
}
*/
//8-(5+3)*(4/6)
//853+46/*-



/*
import java.util.Stack;
//Evolution of postfix Expression
public class Stack2 {
    public static void main(String[] args) {
        String str = "953+4*6/-";
        Stack<Integer> val = new Stack<>();
        for(int i =0; i<str.length();i++)
        {
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                val.push(ascii - 48);
            }
            else {
                int v2 = val.pop();
                int v1 = val.pop();
                if(ch == '+') val.push(v1+v2);
                if(ch == '-') val.push(v1-v2);
                if(ch == '*') val.push(v1*v2);
                if(ch == '/') val.push(v1/v2);
            }
        }
        System.out.println(val.peek());
    }
}
// 4 -- answer
*/



/*
import java.util.Stack;
//Evolution of postfix Expression
public class Stack2 {
    public static void main(String[] args) {
        String str = "-8/*+5376";
        Stack<Integer> val = new Stack<>();
        for(int i = str.length()-1;i >= 0 ; i--)
        {
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57){
                val.push(ascii - 48);
            }
            else {
                int v1 = val.pop();
                int v2 = val.pop();
                if(ch == '+') val.push(v1+v2);
                if(ch == '-') val.push(v1-v2);
                if(ch == '*') val.push(v1*v2);
                if(ch == '/') val.push(v1/v2);
            }
        }
        System.out.println(val.peek());
    }
}
// -1 --- answer
*/


/*
import java.util.Stack;
//Prefix To PostFix Conversion
public class Stack2 {
    public static void main(String[] args) {
        String str = "-9/*+5346";
        Stack<String> val = new Stack<>();

        for(int i = str.length()-1; i>=0; i--)
        {
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57)
            {
                val.push(ch + "");
            }
            else{
                String v1 = val.pop();
                String v2 = val.pop();
                String t = v1 + v2 + ch;

                val.push(t);
            }
        }
        System.out.println(val.peek());
    }
}
//953+4*6/-
*/




/*
import java.util.Stack;
//Prefix To InFix Conversion
public class Stack2 {
    public static void main(String[] args) {
        String str = "-9/*+5346";
        Stack<String> val = new Stack<>();

        for(int i = str.length()-1; i>=0; i--)
        {
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii >= 48 && ascii <= 57)
            {
                val.push(ch + "");
            }
            else{
                String v1 = val.pop();
                String v2 = val.pop();
                String t = "(" + v1 + ch + v2+ ")";

                val.push(t);
            }
        }
        System.out.println(val.peek());
    }
}
//(9-(((5+3)*4)/6))
*/


/*
import java.util.Stack;

//PostFix to Infix Conversion
public class Stack2{
    public static void main(String[] args) {
        String str = "953+4*6/-";
        Stack<String> val = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int ascii = (int) ch;

            //check if this character is a number or not    // 0 to 9
            if (ascii >= 48 && ascii <= 57) {
                val.push(ch + "");
            } else {         //is character is not a number
                String v2 = val.pop();
                String v1 = val.pop();
                char op = ch;
                String t = "(" + v1 + op + v2 + ")";
                val.push(t);

            }
        }
        System.out.println(val.peek());
    }
}
//(9-(((5+3)*4)/6))
*/



import java.util.Stack;

//PostFix TO PreFix
public class Stack2{
    public static void main(String[] args) {
        String str = "953+4*6/-";
        Stack<String> val = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int ascii = (int) ch;

            //check if this character is a number or not    // 0 to 9
            if (ascii >= 48 && ascii <= 57) {
                val.push(ch + "");
            } else {         //is character is not a number
                String v2 = val.pop();
                String v1 = val.pop();
                char op = ch;
                String t = op + v1 + v2;
                val.push(t);

            }
        }
        System.out.println(val.peek());
    }
}
//-9/*+5346














