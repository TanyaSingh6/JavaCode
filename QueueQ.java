package Queue;


import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;


/*
// Reverse first K elements of a queue
public class QueueQ {
    public Queue<Integer> modifyQueue(Queue<Integer> q, int k) {
        Stack<Integer> st = new Stack<>();
        int n = q.size() - k;  // Elements that should remain in order

        // Pop first k elements from queue and push into stack
        while (k-- > 0) {
            st.push(q.poll());
        }

        // Push elements from stack back into queue
        while (!st.isEmpty()) {
            q.add(st.pop());
        }

        // Move remaining elements to the back of the queue
        for (int i = 0; i < n; i++) {
            q.add(q.poll());
        }

        return q;
    }

    public static void main(String[] args) {
        QueueQ rev = new QueueQ();
        Queue<Integer> que = new LinkedList<>();

        // Input: 1 2 3 4 5, k = 3 → Output: 3 2 1 4 5
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);

        Queue<Integer> newq = rev.modifyQueue(que, 3);
        System.out.println(newq);  // Expected Output: [3, 2, 1, 4, 5]
    }
}
//[3, 2, 1, 4, 5]
*/


/*
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int ones = 0;
        int zeroes = 0;

        for(int stud : students){
            if(stud == 0)
                zeroes++;
            else
                ones++;
        }
        for(int sandwich : sandwiches){
            if(sandwich == 0){
                if(zeroes == 0)    //koi student h hi nhi zero sandwich chahiye to return hm return ones
                    return ones;
                else zeroes--;
            }
            else if(sandwich == 1){
                if(ones == 0)
                    return zeroes;
                else ones--;
            }
        }
        return 0; //means sare sandwich ko stu ne consume kr liya
    }
}
*/


/*
//Implement Queue using Stacks
class MyQueue {
    Stack<Integer> input;
    Stack<Integer> output;

    public MyQueue() {
        input  = new Stack<>();
        output = new Stack<>();

    }

    public void push(int x) {
        input.push(x);

    }

    public int pop() {
        peek();
        return output.pop();
    }

    public int peek() {
        if(output.empty())
        {
            while(!input.empty())
                output.push(input.pop());
        }
        return output.peek();
    }

    public boolean empty() {
        return input.empty() && output.empty();
    }
}
*/



/*
//TC=O(N)  && SC=0(N)
//First Negative Integer in Every Window Of Size k
class Solution {
    public long[] printFirstNegativeInteger(long A[], int N, int K){
        Queue<Integer> q = new LinkedList<>();
        long[] res = new long[N-K+1];
        for(int i =0; i<N; i++){
            if(A[i]<0)
                q.add(i);
        }
        for(int i =0; i < N-K+1;i++){
            if(q.size() != 0 && q.peek() < i) q.remove();
            if(q.size() != 0 && q.peek() <= i+k-1) res[i] = A[q.peek()];
        }
        return res;
    }
}
*/










