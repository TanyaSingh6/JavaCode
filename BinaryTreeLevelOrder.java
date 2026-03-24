package BinaryTree.Tree2;


/*
//But this not a best Method but good one
class Solution {
    private int levels(TreeNode root){
        if(root==null) return ;
        if(level>lvl) return;             //jo level chahiye wo mil gaya to aage jane ki jarurat hi nhi hai
        return 1 + Math.max(levels(root.left),levels(root.right));
    }
    private void nThLevel(TreeNode root, int level, int lvl,List<Integer> arr){
        if(root==null) return;
        if(level==lvl) arr.add(root.val);        //we not print here we simply add root value
        nThLevel(root.left,level+1,lvl,arr);
        nThLevel(root.right,level+1,lvl,arr);  //lvl is a destination level
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        int lvl = levels(root);
        for(int i=0;i<=lvl-1;i++){
            List<Integer> arr = new ArrayList<>();  //this is a blank arrayList for each level
            nThLevel(root,0,i,arr);                 //i in a for loop
            ans.add(arr);
        }
        return ans;

    }
}
*/
//Input: root = [3,9,20,null,null,15,7]
//Output: [[3],[9,20],[15,7]]
//Example 2:
//
//Input: root = [1]
//Output: [[1]]
//Example 3:
//Input: root = []
//Output: []




//PreOrder Traversal (Iterative)
/*         //TC=O(n)      SC=O(h)  //h is h is level of the tree
class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();     //stack is used as a extra space maximum number if node we let as a extra space
        if(root!=null) st.push(root);         //put all node
        while(st.size()>0){
            TreeNode top = st.pop();
            ans.add(top.val);
            if(top.right!=null) st.push(top.val);
            if(top.left!=null) st.push(top.left);
        }
        return ans;
    }
}
//Input: root = [1,null,2,3]
//Output: [1,2,3]
//Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
//Output: [1,2,4,5,6,7,3,8,9]
//Input: root = []
//Output: []
//Input: root = [1]
//Output: [1]
* */



/*
//Postorder traversal
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        if(root!=null) st.push(root);         //put all node
        while(st.size()>0){
            TreeNode top = st.pop();
            ans.add(top.val);
            if(top.left!=null) st.push(top.left);
            if(top.right!=null) st.push(top.right);
        }
        Collections.reverse(ans);
        return ans;
    }
}
//Input: root = [1,null,2,3]
//Output: [3,2,1]
//Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
//Output: [4,6,7,5,2,9,8,3,1]
//Input: root = []
//Output: []
//Input: root = [1]
//Output: [1]
 */



/*
private static void postorder(Node root{
    Stack<Node> st = new Stack<>();
    List<Integer> ans = new ArrayList<>();
    if(root!=null) st.push(top.left);
    while(st.size()>0){
        Node top = st.pop();
        ans.add(top.val);
        if(top.left!=null) st.push(top.left);
        if(top.right!=null) st.push(top.right);
    }
    Collection.reverse(ans);
    for(int ele : ans){
        System.out.println(ele+ " ");
    }
}


//one way
private static void postorder(Node root{
    Stack<Node> st = new Stack<>();
    List<Integer> ans = new ArrayList<>();
    if(root!=null) st.push(top.left);
    while(st.size()>0){
        Node top = st.pop();
        System.out.print(top.val+" ");     //this give the ans wer int he reverse of the postorder
        if(top.left!=null) st.push(top.left);
        if(top.right!=null) st.push(top.right);
    }
    Collection.reverse(ans);
    for(int ele : ans){
        System.out.println(ele+ " ");
    }
}
*/


/*        //TC=O(n)  SC= O(n)    Auxiliary Space : Max Spaace of stack o(N)
//InOrder Traversal
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        TreeNode temp = root;
        while(true){
            if(temp!=null){
                st.push(temp);
                temp = temp.left;
            }
            else{
                if(st.size()==0) break;
                TreeNode top = st.pop();
                ans.add(top.val);
                temp = top.right;
            }
        }
        return ans;
    }
}


//Input: root = [1,null,2,3]
//Output: [1,3,2]
//Input: root = [1,2,3,4,5,null,8,null,null,6,7,9]
//Output: [4,2,6,5,7,1,3,9,8]
//Input: root = []
//Output: []
//Input: root = [1]
//Output: [1]
*/



/*
//Binary Tree Right Side View
class Solution {
    public int levels(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(levels(root.left), levels(root.right));
    }

    public void preorder(TreeNode root, int level, List<Integer> ans) {
        if (root == null) return;
        ans.set(level, root.val);
        preorder(root.left, level + 1, ans);
        preorder(root.right, level + 1, ans);
    }

    public List<Integer> rightSideView(TreeNode root) {
        int n = levels(root);
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ans.add(0);
        }
        preorder(root, 0, ans);
        return ans;

    }
}
//Input: root = [1,2,3,null,5,null,4]
//Output: [1,3,4]
//Input: root = [1,2,3,4,null,null,null,5]
//Output: [1,3,4,5]
//Input: root = [1,null,3]
//Output: [1,3]
//Input: root = []
//Output: []
*/



/*
//Balanced Binary Tree
//1st Way
class Solution {
    public int levels(TreeNode root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null) return true;
        int diff = Math.abs(levels(root.left) - levels(root.right));
        if(diff>1) return false;
        boolean lst = isBalanced(root.left);
        if(lst==false) return false;
        boolean rst = isBalanced(root.right);
        if(rst==false) return false;
        return true;
    }
}


//also write 2nd Way
class Solution {
    public int levels(TreeNode root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));        //Tno - n + n-1 n-2 ...1     //TC = O(N2)
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null) return true;
        int diff = Math.abs(levels(root.left) - levels(root.right));
        if(diff>1) return false;
        return isBalanced(root.left) && isBalanced(root.right);
    }
}



//3RD way better way
class Solution {
//    static boolean ans;
//    public int levels(TreeNode root){
     public int levels(TreeNode root, boolean[] ans){
        if(root==null) return 0;
        int leftLevels = levels(root.left,ans);
        int rightLevels = levels(root.right,ans);

//        int leftLevels = levels(root.left);
//        int rightLevels = levels(root.right);

        int diff = Math.abs(leftLevels-rightLevels);
        if(diff>1) ans[0] = false;
//        if(diff>1) ans = false;
        return 1 + Math.max(leftLevels,rightLevels);
    }
    public boolean isBalanced(TreeNode root) {
        boolean[] ans = {true};
        levels(root,ans);
        return ans[0];
//        ans = true;
//        levels(root);         //TC = O(n)
//        return ans;
    }
}
Input: root = [3,9,20,null,null,15,7]
Output: true
Input: root = [1,2,2,3,3,null,null,4,4]
Output: false
Input: root = []
Output: true
*/



/*
// Diameter of Binary Tree [O(n) Approach]
class Solution {
    public int levels(TreeNode root, int[] maxDia){
        if(root==null) return 0;
        int leftLevels = levels(root.left,maxDia);
        int rightLevels = levels(root.right,maxDia);
        int dia = leftLevels + rightLevels;
        maxDia[0] = Math.max(dia,maxDia[0]);
        return 1 + Math.max(leftLevels,rightLevels);
    }
    public int diameterOfBinaryTree(TreeNode root){
        int[] maxDia = {0};
        levels(root,maxDia);
        return maxDia[0];
    }
}
*/



/*  //Path Sum 2
class Solution {
    public List<Integer> copy(List<Integer> arr){
        List<Integer> list = new ArrayList<>();      //create empty arraylist
        for(int ele : arr){
            list.add(ele);       //add inlist
        }
        return list;
    }
    public void helper(TreeNode root, int target, List<Integer> arr, List<List<Integer>> ans){
        if(root==null) return;
        if(root.left==null && root.right==null){   //when leaf nodes
            if(root.val==target){
                arr.add(root.val);
                ans.add(arr);
            }
            return;
        }
        arr.add(root.val);
        List<Integer> arr1 = copy(arr);       //there are two array
        List<Integer> arr2 = copy(arr);
        helper(root.left,target-root.val,arr1,ans);
        helper(root.right,target-root.val,arr2,ans);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<Integer>();
        helper(root,targetSum,arr,ans);
        return ans;
    }
}
//Input: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
//Output: [[5,4,11,2],[5,8,4,5]]
//Explanation: There are two paths whose sum equals targetSum:
//5 + 4 + 11 + 2 = 22
//5 + 8 + 4 + 5 = 22
//Input: root = [1,2,3], targetSum = 5
//Output: []
//Input: root = [1,2], targetSum = 0
//Output: []
*/



/*
//Path Sum 3
class Solution {
    public int helper(TreeNode root, long sum) {
        if(root==null) return 0;
        int count = 0;
        if(root.val==sum) count++;
        count += helper(root.left,sum-root.val) + helper(root.right,sum-root.val);
        return count;
    }
    public int pathSum(TreeNode root, int sum){
        if(root==null) return 0;
        return helper(root,sum) + pathSum(root.left,sum) + pathSum(root.right,sum);
    }
}
//Input: root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
//Output: 3
//Explanation: The paths that sum to 8 are shown.
//Input: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
//Output: 3
*/


/*
//Construct Binary Tree in preOrder and Postorder traversal
class Solution {
    public TreeNode helper(int[] preorder, int[] inorder, int prelo, int prehi, int inlo, int inhi) {
        if (prelo > prehi || inlo > inhi) return null;
        TreeNode root = new TreeNode(preorder[prelo]);
        int r = inlo; // Start from inlo, not 0
        while (inorder[r] != preorder[prelo]) {
            r++;
        }
        int leftsize = r - inlo;
        root.left = helper(preorder, inorder, prelo + 1, prelo + leftsize, inlo, r - 1);
        root.right = helper(preorder, inorder, prelo + leftsize + 1, prehi, r + 1, inhi);
        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        return helper(preorder, inorder, 0, n - 1, 0, n - 1);
    }
}
//Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
//Output: [3,9,20,null,null,15,7]
//Example 2:
//
//Input: preorder = [-1], inorder = [-1]
//Output: [-1]
*/




















//Counstruct BinaryTree from Preorder & Inorder Traversal