package Linkedlist;


/*
//Delete Node in Linked List
class Solution {
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }
}
*/




/*
 // Middle of the LinkedList
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int len = 0;
        while (temp != null) {
            temp = temp.next;
            len++;
        }

        int mid = len / 2;
        temp = head;

        for (int i = 0; i < mid; i++) {
            temp = temp.next;
        }
        return temp;
    }
}
*/




//Remove Nth Node from End of list    //19







/*
//Intersection of two LinedList
//Remove Nth Node from End of List
public class LinkedList2 {
    public static void main(String[] args) {

        public class Solution {
            public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
                // Calculate the lengths of both linked lists
                int lenA = 0, lenB = 0;
                ListNode tempA = headA, tempB = headB;

                while (tempA != null) {
                    lenA++;
                    tempA = tempA.next;
                }

                while (tempB != null) {
                    lenB++;
                    tempB = tempB.next;
                }

                // Reset pointers
                tempA = headA;
                tempB = headB;

                // Move the longer list's pointer forward to align both lists
                if (lenA > lenB) {
                    for (int i = 0; i < lenA - lenB; i++) {
                        tempA = tempA.next;
                    }
                } else {
                    for (int i = 0; i < lenB - lenA; i++) {
                        tempB = tempB.next;
                    }
                }
                // Traverse both lists together until intersection is found
                while (tempA != tempB) {
                    tempA = tempA.next;
                    tempB = tempB.next;
                }
                // Either the intersection node or null
                return tempA;
            }
        }
    }
}
*/



/*
//Linked List Cycle
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(fast==slow) return true;
        }
        return false;

    }
}
*/



/*
//LinkedList Cycle 2
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head==null || head.next==null) return null;
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(fast==slow) break;
        }
        if(fast!=slow) return null;
        ListNode temp = head;
        while(temp!=slow){
            slow = slow.next;
            temp = temp.next;
        }
        return slow;
    }
}
*/




/*
//Remove Duplicate from Sorted Array
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null) return head;
        if(head==null) return head;
        ListNode a = head;
        ListNode b = head;
        while(b!= null){
            if(b.val==a.val) b = b.next;   //if a val = to b val b ko aage bada do
            else{
                a.next = b;
                a = b;      //phir a ko b pr le ke jao
            }
        }
        a.next = null;     //a.next = b   you can also write
        return head;
    }
}

*/


//Remove Duplicates from Sorted List 2





/*
//Rotated List
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null ) return head;      //if only one element exit then
        ListNode temp = head;
        int n=0;
        while(temp!=null){
            temp = temp.next;         //coutn n length
            n++;
        }
        k %= n;
        if(k==0) return head;                 //if we rotate 0 times then its still same so we return head

        ListNode slow = head;
        ListNode fast = head;
        for(int i=1; i<=k; i++){
            fast = fast.next;        //first move fast k times
        }
        while(fast.next!=null){
            slow = slow.next;       //now move slow and fast both
            fast = fast.next;
        }
        ListNode newHead = slow.next;
        slow.next = null;
        fast.next = head;
        return newHead;

    }
}
*/


/*
//Merged 2 sorted lists
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(100);     //dummy created for putting the temp  value
        ListNode temp = dummy;
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        while(temp1!=null && temp2!=null){
            if(temp1.val<=temp2.val){
                temp.next = temp1;
                temp1 = temp1.next;
            }
            else{
                temp.next = temp2;
                temp2 = temp2.next;
            }
            temp = temp.next;
        }
        if(temp1==null) temp.next = temp2;     //if someone come on the null then do nothing just put temp.next=t2
        else temp.next = temp1;
        return dummy.next;
    }
}
*/


/*
//Sort List_Decode
//<---Merge Sort Algo  & merge 2 Sorted array----#hints
class Solution {
    public ListNode merge(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(100);     //dummy created for putting the temp  value
        ListNode temp = dummy;
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        while(temp1!=null && temp2!=null){
            if(temp1.val<=temp2.val){
                temp.next = temp1;
                temp1 = temp1.next;
            }
            else{
                temp.next = temp2;
                temp2 = temp2.next;
            }
            temp = temp.next;
        }
        if(temp1==null) temp.next = temp2;     //if someone come on the null then do nothing just put temp.next=t2
        else temp.next = temp1;
        return dummy.next;
    }

    public ListNode sortList(ListNode head) {
        if(head==null|| head.next==null) return head;
        ListNode firstHalf = head;                              //a=firsthalf
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode secondHalf = slow.next;     //ye void ke function nhi hai ListNode return kr rhe hai  b= secondhalf
        slow.next = null;                   //now slow.next = null and break
        firstHalf = sortList(firstHalf);
        secondHalf = sortList(secondHalf);
        ListNode ans = merge(firstHalf,secondHalf);
        return ans;

    }
}
*/


//Merge K sorted lists ==23



/*
//Partition List
class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode a = new ListNode(-1);
        ListNode b = new ListNode(-1);
        ListNode tempA = a;
        ListNode tempB = b;
        ListNode temp = head;
        while(temp!=null){
            if(temp.val< x){
                tempA.next = temp;       //to put temp value in temp A.next value
                tempA = tempA.next;
            }
            else{            //temp.val>=x
                tempB.next = temp;
                tempB = tempB.next;
            }
            temp = temp.next;
        }
        tempB.next = null;    //last node
        a = a.next;
        b = b.next;
        if(a==null) return b;           //a is empty tghen return null
        tempA.next = b;     //list A attached to list b
        return a;
    }
}
*/



//Odd Even LinkedList --328





//Swap nodes in pairs




/*
//Reverse LinkedList--206
//By Iterative Method     Time Complexcity is O(n)    Extra space used= O(1)
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        ListNode Next = null;  // Initialize next to null instead of head

        while (curr != null) {
            Next = curr.next;  // Save the next node
            curr.next = prev;  // Reverse the current node's pointer
            prev = curr;       // Move prev one step forward
            curr = Next;       // Move curr one step forward
        }

        return prev;  // prev will be the new head of the reversed list
    }
}
*/


/*
//Reverse LinkedList by the Recursive Solution  //206
//By reverse method
class Solution{
    public ListNode reverseList(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode a = head.next;
        ListNode newHead = reverseList(a);
        a.next = head;
        head.next = null;
        return newHead;
    }
}
*/


/*
//Palindrome Linked List
//Method 1
class Solution {
    public ListNode reverseList(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode a = head.next;
        ListNode newHead = reverseList(a);
        a.next = head;
        head.next = null;
        return newHead;
    }

    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode j = reverseList(slow);
        ListNode i = head;
        while(j!=null){
            if(i.val!=j.val) return false;
            i = i.next;
            j = j.next;
        }
        return true;

    }
}
*/



// //Method-2
// class Solution {
//

//     public boolean isPalindrome(ListNode head) {
//         if(head.next==null) return true;
//         //create a deep cpoy
//         ListNode newHead = new ListNode(head.val);      // a node create in which head value
//         ListNode t1 = head.next;
//         ListNode t2 =  newHead;
//         while(t1!=null){          //until t1 not equal to null create a new node
//             ListNode temp = new ListNode(t1.val);     //new node create           //t1 ki value dal di
//                 t2.next = temp;   //t2.next ko temp bana do
//                 t2 = t2.next;   // //t2 move one step
//                 t1 = t1.next;
//         }                                  //now a dweep copy created
//         newHead = reverseList(newHead);    //now reverse this linked list
//         t1 = head;        //now t1 on head and compared value with t2
//         t2 = newHead;     //t2 on newHead
//         while(t1!=null){
//             if(t1.val!=t2.val) return false;
//             t2 = t2.next;
//             t1 = t1.next;

//         }
//         return true;

//     }
// }



//Maximum Twin Sum Of a Linked List




/*
//Reversed Linked List -II
class Solution {
    public ListNode reverseList(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode a = head.next;
        ListNode newHead = reverseList(a);
        a.next = head;
        head.next = null;
        return newHead;
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode a = null, b = null, c = null, d = null;
        int pos = 1;
        ListNode temp = head;
        while(temp!=null){
            if(pos==left-1) a = temp;
            if(pos==left) b = temp;
            if(pos==right) c = temp;
            if(pos==right+1) d = temp;
            temp = temp.next;
            pos++;
        }
        if(a!=null) a.next = null;
        if(c!=null) c.next = null;
        reverseList(b);
        if(a!=null) a.next = c;  //if a is not null so connec to c
        b.next = d;
        if(a==null) return c;
        return head;
    }
}
*/


//Also do it in one pass



/*
//Reorder List
class Solution {
    public ListNode reverseList(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        ListNode Next = null;
        while(curr!=null){
            Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }
        return prev;
    }
    public ListNode middleNode(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast.next!=null && fast.next.next!=null){     //this for a left middle
            slow = slow.next;
            fast = fast.next.next;
        }
        return  slow;
    }
    public void reorderList(ListNode head) {     //ll1
        ListNode leftMiddle = middleNode(head);      //this give to us left Middle
        ListNode head2 = leftMiddle.next;   //mark by head2
        leftMiddle.next = null;
        head2 = reverseList(head2);
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        while(head!=null && head2!=null){
            temp.next = head;
            head = head.next;
            temp = temp.next;
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        if(head==null) temp.next = head2;   //to head2 se connect kr denge
        if(head2==null) temp.next = head;
        head = dummy.next;
    }
}
*/




/*
//Add Two Numbers
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        int carry = 0;
        while(l1!=null || l2!=null){     //dono me se agr koi bhi null or gaya to
            int val1 = 0, val2 = 0;
            if(l1!=null) val1 = l1.val;
            if(l2!=null) val2 = l2.val;
            int num = val1 + val2 + carry;     //l1 & l2 is  listnode
            ListNode node = new ListNode(num%10);     //create a new node
            temp.next = node;        //connect to temp to node
            temp = temp.next;        //move temp forward
            if(num>9) carry = 1;
            else carry = 0;       //if its not greater than 9 than the value is 0;
            if(l1!=null) l1 = l1.next;    //we go in l1 when l1 not equal to zero
            if(l2!=null) l2 = l2.next;
        }
        if(carry==1){
            ListNode node = new ListNode(1);   //create another list for last node
            temp.next = node;
            temp = temp.next;
        }
        return dummy.next;
    }
}
*/



/*
//Split Linked List in Parts
class Solution {
    public int lengthOfList(ListNode head){   //Calculate the length code
        int n =0;
        ListNode temp = head;
        while(temp!=null){
            temp = temp.next;
            n++;
        }
        return n ;
    }
    public ListNode[] splitListToParts(ListNode head, int k) {  //ListNode[] is a linkedlist array
        int n = lengthOfList(head);
        int size = n/k;        //parts    //   n/k+1
        int extra = n%k;
        ListNode[] arr = new ListNode[k];            //make array
        int idx = 0;             //idx abhi zero hai uspe hm value put kaenge
        ListNode temp = head;
        int len = 1;
        while(temp!=null){
            int s = size;             //parts size
            if(extra>0) s++;
            if(len==1) arr[idx++] = temp;        //when length is one then we add int the arraylist
            if(len==s){
                ListNode a = temp.next;      //first save the temp.next
                temp.next = null;        //tor diya
                temp = a;          //temp ko a pr send karo means next parts
                len = 1;           //make sore that next time the length will be one
                extra--;             // means 4 4 wali length hamesha nhi hogi
            }
            else{
                len++;
                temp = temp.next;
            }
        }
        return arr;
    }

}
*/




//Reverse Nodes in K- Nodes






/*
//Find the Maximum amd Maximum Number Of Nodes Between Citical Points
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ListNode left = head;
        ListNode mid = head.next;
        ListNode right = head.next.next;
        int first = -1, last = -1;
        int idx = 1;
        int[] arr = {-1,-1};
        int minDistance = Integer.MAX_VALUE;  //max distance
        while(right!=null){
            if(mid.val<left.val && mid.val<right.val || mid.val>left.val && mid.val>right.val){
                if(first==-1) first = idx;     //if -1 means only consume first value
                if(last!=-1){
                    int dist = idx - last;   //abhi ka distance jo phale wala last hai
                    minDistance = Math.min(minDistance,dist);   //minimum distance //ahi jo min distance hai , jo ahi diastance nkala hai

                }
                last = idx;
            }
            idx++;
            left = left.next;
            mid = mid.next;
            right = right.next;

        }
        if(first==last) return arr;       //0 ans 1 critical point
        int maxDistance = last - first;
        arr[0] = minDistance;
        arr[1] = maxDistance;
        return arr;

    }
}
*/



/*
//Copy List with Random Pointer   //TC= O(n);  SC= O(n);
class Solution {
    public Node deepCopy(Node head){
        Node head2 = new Node(head.val);
        Node t1 = head.next;
        Node t2 = head2;
        while(t1!=null){
            Node temp = new Node(t1.val);
            t2.next = temp;
            t2 = t2.next;
            t1 = t1.next;
        }
        return head2;
    }

    public void connectAlternatively(Node head, Node head2){
        Node t1 = head;  //node t1 jo head pr hai
        Node t2 = head2;
        Node dummy = new Node(-1);   //dummy node whose have value
        Node t = dummy;
        while(t1!=null && t2!=null){
            t.next = t1;
            t1 = t1.next;
            t = t.next;
            t.next = t2;
            t2 = t2.next;
            t = t.next;
        }

    }
    public void split(Node head, Node head2){
        Node t1 = head;
        Node t2 = head2;
        while(t1!=null){
            t1.next = t2.next;
            t1 = t1.next;
            if(t1==null) break; //if t2 on null then break
            t2.next = t1.next;
            t2 = t2.next;
        }
    }
    public void assignRandom(Node head, Node head2){

        Node t1 = head;
        Node t2 = head2;
        while(t1!=null){
            t2 = t1.next;
            if(t1.random!=null) t2.random = t1.random.next;    //if t1 is null t2 ko bhi null rahne do
            t1 = t1.next.next;   //aage badah do
        }
    }
    public Node copyRandomList(Node head) {    //node head2 node because its given
        if(head==null) return null;    //if headlist is null return head there is no deep copy
        //Step 1: Create deep copy w/o random connections
        Node head2 = deepCopy(head);
        //Step 2: Join head and head2 alternatively
        connectAlternatively(head,head2);
        //Step: 3 Assign random pointers
        assignRandom(head,head2);
        //Step 4: Split the LinkedList
        split(head,head2);
        return head2;
    }
}
*/






















