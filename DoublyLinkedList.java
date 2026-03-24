package Linkedlist;




//PRINT ,  REVERSE ,   DISPLAY
class dNode{
    int val;
    dNode next;
    dNode prev;
    dNode(int val){
        this.val = val;
    }
}
class DLL{
    dNode head;
    dNode tail;
    int size;
    void display(){
        dNode temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    void insertAtTail(int val){
        dNode temp = new dNode(val);
        if(size==0) head = tail = temp;
        else{
            tail.next = temp;
            temp.prev = tail;   //extra line
            tail = temp;
        }
        size++;
    }
    void insertAtHead(int val){
        dNode temp = new dNode(val);
        if(size==0) head = tail = temp;
        else{
            temp.next = head;
            temp.prev = tail;   //extra line
            head = temp;
        }
        size++;
    }
    void insert(int idx, int val){
        if(idx==0){
            insertAtHead(val);
            return;
        }
        if(idx==size){
            insertAtTail(val);
            return;
        }
        if(idx>size || idx<0){
            System.out.println("Invalid Index!");
            return;
        }
        dNode temp = new dNode(val);   //create a dummy node
        dNode x = head;
        for(int i=1;i<idx-1;i++){
            x = x.next;
        }
        dNode y = x.next;
        x.next = temp; temp.prev = x;
        y.prev = temp; temp.next = y;
        size++;
    }
    void deleteAtHead() throws Error{
        if(head==null) throw new Error("List is Empty");
        head = head.next;
        head.prev = null;   //extra
        size--;
    }
    void deleteAtTail() throws Error{                    //this happen in double linklist
        if(size==0) throw new Error("List is Empty");   //head==null ---you can also write in place of size==0
        tail = tail.prev;
        tail.next = null;   //extra
        size--;
    }
    void delete(int idx) throws Error{
        if(idx==0){
            deleteAtHead();
            return;
        }
        if(idx==size-1){
            deleteAtTail();
            return;
        }
        if(idx<0 || idx>=size)
            throw new Error("Invalid Index");
        dNode temp = head;
        for(int i=1;i<=idx-1;i++){
            temp = temp.next;
        }

        temp.next = temp.next.next;   //important lines
        temp = temp.next;          //extra
        temp.prev = temp.prev.prev;     //extra
        size--;
    }

}
public class DoublyLinkedList {
    public static void print(dNode head){
        dNode temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");   //10 20 30 40
            temp = temp.next;
        }
        System.out.println();
    }

    public static void printReverse(dNode tail){
        dNode temp = tail;
        while(temp!=null){
            System.out.print(temp.val+" ");   //40 30 20 10
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void display(dNode node){
        dNode temp = node;                  //first we try to find the head  //jo bhi node hai temp ko uspr rakha
        while(temp.prev!=null){
            temp = temp.prev;        //temp ko piche leke jate raho jab tak null na ho
        }
        // now temp is at head
        print(temp);                //10 20 30 40       //by temp we pass the head

    }

    public static void main(String[] args) {
//        dNode a = new dNode(10);
//        dNode b = new dNode(20);
//        dNode c = new dNode(30);
//        dNode d = new dNode(40);
//        a.next = b; b.prev = a;
//        b.next = c; c. prev = b;
//        c.next = d; d.prev = c;
//        print(a);
//        printReverse(d);
//        display(c);

        DLL list = new DLL();
        list.display();
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.display();
        list.insertAtTail(40);
        list.display();
        System.out.println(list.size);
        list.insertAtHead(50);
        list.display();
        list.insert(2,80);
        list.display();
        list.insert(5,2000);  //delete nhi hota hai jur jata hai
        list.display();
        list.delete(3);
        list.display();
    }
}
//10 20 30
//10 20 30 40
//4
//50 10 20 30 40
//50 80 10 20 30 40
//50 80 10 20 2000 30 40
//50 80 10 2000 30 40






//create get--->  head,tail,idx    set--> head,tail,idx










//DLL list = new DLL();  ---and make class



//Check doublelinklist is palindrome or not



//Insertion  and Deletion















