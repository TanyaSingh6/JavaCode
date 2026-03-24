package BinaryTree;

/*
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
//Implementation of BinaryTree
public class NodeOfTree {
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(41);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(5);
        Node f = new Node(6);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = f;

        e.val = 98;
        a.left.right.val = 90;
        System.out.println(e.val);      //90  -- same answer
        System.out.println(a.left.right.val);      //90

        Node g = new Node(10);
        Node h = new Node(20);
        c.left = g; e.right = h;

//        a.left = null;           //1 3 10 6

        display(a);

    }
    //display
    private static void display(Node root){
        if(root==null) return;       //Base Case
        System.out.print(root.val+" ");    //Self
        display(root.left);       //Left SubTree
        display(root.right);     //Right SubTree
    }
}
//90
//90
//1 41 2 90 3 6

//90
//90
//1 41 2 90 20 3 10 6 
*/



/*
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
//Implementation of BinaryTree
public class NodeOfTree {
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(41);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(5);
        Node f = new Node(6);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = f;
        Node g = new Node(10);
        Node h = new Node(20);
        c.left = g; e.right = h;
        display(a);
        System.out.println();
        System.out.println(sum(a));           //88
        System.out.println(max(a));
        System.out.println(size(a));
        System.out.println(levels(a));
    }
    private static int sum(Node root){
        if(root==null) return 0;
        return root.val +  sum(root.left) + sum(root.right);
    }
    private static int size(Node root){
        if(root==null) return 0;
        return 1 +  size(root.left) + size(root.right);
    }
    private static int levels(Node root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));
    }

    private static void display(Node root) {
        if (root == null) return;       //Base Case
        System.out.print(root.val + " ");    //Self
        display(root.left);       //Left SubTree
        display(root.right);     //Right SubTree
    }
    private static int max(Node root){
        if(root==null) return Integer.MIN_VALUE;
        int a = root.val;
        return Math.max(root.val,Math.max(max(root.left),max(root.right)));
    }
};
//1 41 2 5 20 3 10 6
//88
//41
//8
//4
*/


import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;



/*
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
//Implementation of BinaryTree
public class NodeOfTree {
    static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        Node h = new Node(8);
        Node i = new Node(9);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
        e.left = h;
        f.right = i;
        System.out.print("PreOrder : ");
        preorder(a);
        System.out.println();
        System.out.print("InOrder: ");
        inorder(a);
        System.out.println();
        System.out.print("PostOrder: ");
        postorder(a);
        System.out.println();
        System.out.print("Level Order : ");
        levelOrder(a);
//        System.out.println("Enter n : ");
//        n = sc.nextInt();
//        nThLevel(a,0);

        //Level order traversal by the help of nth order
        for(int x = 0; x<=3; x++){
            n = x;
            nThLevel(a,0);
            System.out.println();
        }
        System.out.println();
    }
    private static void nThLevel(Node root, int level){
        if(root==null) return;
        if(level==n) System.out.print(root.val+" ");     //in the case of preorder , inorder, postorder answer same
        nThLevel(root.left, level+1);
        nThLevel(root.right,level+1);
    }
    private static void levelOrder(Node root){          //BFS
        Queue<Node> q = new LinkedList<>();
        if(root!=null) q.add(root);     //null na ho to hi add krna
        while(q.size()>0){
            Node front = q.remove();
            System.out.print(front.val+" ");  //and print that val which we remove
            if(front.left!=null) q.add(front.left);
            if(front.right!=null) q.add(front.right);

        }
        System.out.println();
    }
    private static void preorder(Node root) {             //display
        if (root == null) return;       //Base Case
        System.out.print(root.val + " ");    //Self
        preorder(root.left);       //Left SubTree
        preorder(root.right);     //Right SubTree
    }
    private static void inorder(Node root) {
        if (root == null) return;       //Base Case
        inorder(root.left);       //Left SubTree
        System.out.print(root.val + " ");    //Self
        inorder(root.right);     //Right SubTree
    }
    private static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
}
//PreOrder : 1 2 4 5 8 3 6 9 7
//InOrder: 4 2 8 5 1 6 9 3 7
//PostOrder: 4 8 5 2 9 6 7 3 1
//Level Order : 1 2 3 4 5 6 7 8 9
//1
//2 3
//4 5 6 7
//8 9
*/




/*
//Binary Tree PreOrder Traversal
class Solution {
    private void helper(TreeNode root, List<Integer> ans){ // as reference as a member
        if(root==null) return;
        ans.add(root.val);
        helper(root.left,ans);
        helper(root.right,ans);
    }
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        helper(root,ans);
        //    preorder(root,ans);
        return ans;
    }
}
//Input: root = [1,null,2,3]
//Output: [1,2,3]

//Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
//Output: [1,2,4,5,6,7,3,8,9]
*/



/*
//Binary Tree Inorder Traversal
class Solution {
    private void helper(TreeNode root, List<Integer> ans){ // as reference as a member
        if(root==null) return;
        helper(root.left,ans);
        ans.add(root.val);
        helper(root.right,ans);
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        helper(root,ans);
        return ans;

    }
}
//Example 1:
//Input: root = [1,null,2,3]
//Output: [1,3,2]

//Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
//Output: [4,2,6,5,7,1,3,9,8]
*/


/*
//Binary Tree PostOrder Traversal
class Solution {
    private void helper(TreeNode root, List<Integer> ans){ // as reference as a member
        if(root==null) return;
        helper(root.left,ans);
        helper(root.right,ans);
        ans.add(root.val);
    }
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        helper(root,ans);
        return ans;
    }
}
//Input: root = [1,null,2,3]
//Output: [3,2,1]

//Example 2:
//Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
//Output: [4,6,7,5,2,9,8,3,1]
*/


/*
//Invert Binary Tree
class Solution {
    public TreeNode invertTree(TreeNode root) {
        if(root==null) return root;
        if(root.left==null && root.right==null) return root;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}
//Input: root = [4,2,7,1,3,6,9]
//Output: [4,7,2,9,6,3,1]
//Example 2:
//Input: root = [2,1,3]
//Output: [2,3,1]
//Example 3:
//Input: root = []
//Output: []
*/



/*
//Invert Binary Tree --its easy way  //means mirror image
class Solution {
    public void invert(TreeNode root) {
        if(root==null) return;
        if(root.left==null && root.right==null) return;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
    }
    public TreeNode invertTree(TreeNode root){
        invert(root);
        return root;
    }
}
*/


/*
//Invert without void
class Solution {
    public TreeNode invertTree(TreeNode root) {
        if(root==null) return root;
        if(root.left==null && root.right==null) return root;
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}
*/


/*
//Same Tree -- Structure same and value same   //100
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null) return true;
        if(p==null && q!=null) return false;
        if(p!=null && q==null) return false;
        if(p.val!=q.val) return false;
        if(!isSameTree(p.left,q.left)) return false;
        if(!isSameTree(p.right,q.right)) return false;
        return true;
    }
}
*/

/*
//Optimisied Way of Same Tree
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val!=q.val) return false;
        if(!isSameTree(p.left,q.left)) return false;
        if(!isSameTree(p.right,q.right)) return false;
        return true;
    }
}
 */


//Symmetric 101


/*
//LARGEST PATH OF THE BINARY TREE
//Diameter of Binary Tree
class Solution {
    public int max(int a,int b,int c){
        return Math.max(a,Math.max(b,c));
    }
    public int levels(TreeNode root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if (root==null) return 0;  //null means does not exist   //levels nikale ka code
        int myDia = levels(root.left)+ levels(root.right);
        int leftDia = diameterOfBinaryTree(root.left);
        int rightDia = diameterOfBinaryTree(root.right);
        return max(myDia,leftDia,rightDia);
    }
}
//Input: root = [1,2,3,4,5]
//Output: 3
//Explanation: 3 is the length of the path [4,2,1,3] or [5,2,1,3].
//Example 2:
//Input: root = [1,2]
//Output: 1
*/


/*
//Lowest Common Ancestor Of Binary Tree
class Solution {
    public boolean exists(TreeNode root, TreeNode node) {
        if (root == null) return false;     //aap null tak pahuche ja rahe ho pr aapka answer nhi mil rha hai
        if (root == node) return true;
        return exists(root.left, node) || exists(root.right, node);
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;

        boolean pLiesInLST = exists(root.left, p);        //agr ye dono mr se koi bhi sahi hua to return root
        boolean qLiesInLST = exists(root.left, q);

        if (pLiesInLST && qLiesInLST) {
            return lowestCommonAncestor(root.left, p, q);           //if dono in left tree
        } else if (!pLiesInLST && !qLiesInLST) {      //orpLiesCommonAncestor
            return lowestCommonAncestor(root.right, p, q);     //if dono in right tree
        } else {
            return root;
        }
    }                                //left side or rigth side me chek karenge ki value kis side hai or agr root pr value hoga to root return kr denge
}
//Input: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
//Output: 3
//So, their lowest common ancestor is 3 — it is the first node where both p and q split into different sides.
//Explanation: The LCA of nodes 5 and 1 is 3.
//Example 2:
//Input: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
//Output: 5
//Explanation: The LCA of nodes 5 and 4 is 5, since a node can be a descendant of itself according to the LCA definition.
//Example 3:
//Input: root = [1,2], p = 1, q = 2
//Output: 1
*/



/*
//Binary Tree Path
class Solution {
    public void path(TreeNode root, String s, List<String> ans){
        if(root==null) return ;
        if(root.left==null && root.right==null){
            s += root.val;
            ans.add(s);
            return;
        }
        path(root.left,s+root.val+"->",ans);
        path(root.right,s+root.val+"->", ans);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        path(root,"",ans);
        return ans;
    }
}
*/
//Input: root = [1,2,3,null,5]
//Output: ["1->2->5","1->3"]
//Example 2:
//
//Input: root = [1]
//Output: ["1"]




/*
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}


public class NodeOfTree {
    public static class Pair{
        Node node;
        int level;
        Pair(Node node, int level){
            this.node = node;
            this.level = level;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        Node h = new Node(8);
        Node i = new Node(9);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
        e.left = h;
        f.right = i;
        System.out.print("PreOrder : ");
        preorder(a);
        System.out.println();
        System.out.print("InOrder: ");
        inorder(a);
        System.out.println();
        System.out.print("PostOrder: ");
        postorder(a);
        System.out.println();
        System.out.println("Level Order : ");
        levelOrder(a);
//        System.out.println("Enter n : ");
//        n = sc.nextInt();
//        nThLevel(a,0);

    }
    private static void levelOrder(Node root){          //BFS
        int prevlevel = 0;
        Queue<Pair> q = new LinkedList<>();
        Pair p = new Pair(root,0);               //
        if(root!=null) q.add(p);                      // first way to write in this way
//        if(root!=null) q.add(new Pair(root,0));
        //       if(root!=null) q.add(new Pair(root,0));     //null na ho to hi add krna
        while(q.size()>0){                      //jab tak queue ki size khali nhi hota aap same kaam kr sakte ho
            Pair front = q.remove();         //pair have node and value //q ke andar ek chij ki do element dal rhi thi     //q remove krne pe ek pair dega
            Node temp = front.node;
            int lvl = front.level;
            if(lvl!=prevlevel){
                System.out.println();
                prevlevel++;             //node ko bahar nikala
            }

            System.out.print(temp.val+" ");  //and print that val which we remove         ///node ko print kiya

            if(temp.left!=null) q.add(new Pair(temp.left,lvl+1));
            if(temp.right!=null) q.add(new Pair(temp.right,lvl+1));

//            if(front.node.left!=null) q.add(front.left);      //you can also write in this way in place of front.node.tamp use front temp

        }
        System.out.println();
    }
    private static void preorder(Node root) {             //display
        if (root == null) return;       //Base Case
        System.out.print(root.val + " ");    //Self
        preorder(root.left);       //Left SubTree
        preorder(root.right);     //Right SubTree
    }
    private static void inorder(Node root) {
        if (root == null) return;       //Base Case
        inorder(root.left);       //Left SubTree
        System.out.print(root.val + " ");    //Self
        inorder(root.right);     //Right SubTree
    }
    private static void postorder(Node root){
        if(root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
}
*/



 //102   Time complexity = O(n)    S.C = O(n)
/*
class Solution {
    public class Pair{
        TreeNode node;
        int level;
        Pair(TreeNode node, int level){
            this.node = node;
            this.level = level;
        }
    }
    private int levels(TreeNode root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));
    }
    private void BFS(TreeNode root, List<List<Integer>> ans){
        int prevlevel = 0;
        Queue<Pair> q = new LinkedList<>();
         Pair p = new Pair(root,0);
        if(root!=null) q.add(p);
        while(q.size()>0){
            Pair front = q.remove();
            TreeNode temp = front.node;
            int lvl = front.level;
            if(lvl!=prevlevel){
                System.out.println();
                prevlevel++;
            }

            ans.get(lvl).add(temp.val); //integer arraylist have arrylist and add value

            if(temp.left!=null) q.add(new Pair(temp.left,lvl+1));
            if(temp.right!=null) q.add(new Pair(temp.right,lvl+1));
        }
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        int lvl = levels(root);
        for(int i=1;i<=lvl;i++){    //new empty arraylist append
            List<Integer> arr = new ArrayList<>();
            ans.add(arr);
        }
        BFS(root,ans);  //araylist fill by this code
        return ans;


    }
}
//Input: root = [3,9,20,null,null,15,7]
//Output: [[3],[9,20],[15,7]]
//Example 2:
//
//Input: root = [1]
//Output: [[1]]
//Example 3:
//
//Input: root = []
//Output: []
 */


