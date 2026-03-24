package BinaryTree;



//Search in the binary tree
/*
class Solution {
    public TreeNode searchBST(TreeNode root, int val) {
        if(root==null) return null;
        if(root.val<val) return searchBST(root.right,val);
        else if(root.val>val) return searchBST(root.left,val);
        else return root;

    }
}
*/
//Input: root = [4,2,7,1,3], val = 2
//Output: [2,1,3]
//Input: root = [4,2,7,1,3], val = 5
//Output: []


/*
//Rabge sum of bst
class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {
        if(root==null) return 0;
        int sum = rangeSumBST(root.left,low,high) + rangeSumBST(root.right, low, high);
        if(root.val>=low && root.val<=high ) sum += root.val;
        return sum;

    }
}
//but no this way do by the use of binary search tree
//Input: root = [10,5,15,3,7,null,18], low = 7, high = 15
//Output: 32
//Explanation: Nodes 7, 10, and 15 are in the range [7, 15]. 7 + 10 + 15 = 32.
//Input: root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10
//Output: 23
//Explanation: Nodes 6, 7, and 10 are in the range [6, 10]. 6 + 7 + 10 = 23.
*/




/*
//Insert Into A Search Binary Tree
class Solution {
    public void insert(TreeNode root, int val){
        if(val<root.val){   //attach to left
            if(root.left==null) root.left = new TreeNode(val);
            else insert(root.left,val);   //go or in
        }
        else{
            if(root.right==null) root.right = new TreeNode(val);
            else insert(root.right,val);
        }
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null) return new TreeNode(val);
        insert(root,val);
        return root;
    }
}
//Input: root = [4,2,7,1,3], val = 5
//Output: [4,2,7,1,3,5]
//Explanation: Another accepted tree is:
//Input: root = [40,20,60,10,30,50,70], val = 25
//Output: [40,20,60,10,30,50,70,null,null,25]
//Input: root = [4,2,7,1,3,null,null,null,null,null,null], val = 5
//Output: [4,2,7,1,3,5]


//same thing also write in this way best way
class Solution{
   public TreeNode insertIntoBST(TreeNode root, int val){
       if(root==null) return new TreeNode(val);
       if(val<root.val) root.left = insertIntoBST(root.right,val);
       else root.right = insertIntoBST(root.right,val);
       return root;
   }
}
*/



/*
// Validate Binary Search Tree
//not a best code
class Solution {       //In Base Case Time Complexity = O(n.logn)
    private long max(TreeNode root){
        if(root==null) return Long.MIN_VALUE;
        long a = root.val, b = max(root.left), c = max(root.right);
        return Math.max(a,Math.max(b,c));
    }
    private long min(TreeNode root){
        if(root==null) return Long.MAX_VALUE;
        long a = root.val, b = min(root.left), c = min(root.right);
        return Math.min(a,Math.min(b,c));
    }
    public boolean isValidBST(TreeNode root) {    //left ans right value should be equal
        if(root==null) return true;
        if(root.val<=max(root.left)) return false;
        if(root.val>=min(root.right)) return false;
        return isValidBST(root.left) && isValidBST(root.right);
    }
}



//Method  2:  //by the use of inorder traversal         TC=O(N)  SC = O(n)
class Solution{
    public void inorder(TreeNode root, List<Integer> arr){
        if(root==null)return;
        inorder(root.left,arr);
        arr.add(root.val);
        inorder(root.right,arr);
    }
    public boolean isValidBST(TreeNode root){
        List<Integer> arr = new ArrayList<>();
        inorder(root,arr);
        for(int i=1;i<arr.size();i++){
            if(arr.get(i)<=arr.get(i-1)) return false;   //first shold be smaller otherwise return false;
        }
        return true;
    }
}

//method 3 Without using the extra array    //TC = O(N)  //Sc = O(h)
class Solution {
    static boolean flag;
    private long max(TreeNode root){
        if(root==null) return Long.MIN_VALUE;
        long leftMax = max(root.left);
        if(leftMax>=root.val) flag = false;
        long rightMax = max(root.right);
        return Math.max(root.val,Math.max(leftMax,rightMax));
    }
    private long min(TreeNode root){
        if(root==null) return Long.MAX_VALUE;
        long leftMin = min(root.left);
        long rightMin = min(root.right);
        if(rightMin<=root.val) flag = false;
        return Math.min(root.val,Math.min(leftMin,rightMin));
    }
    public boolean isValidBST(TreeNode root) {
        flag = true;
        max(root);
        min(root);
        return flag;
    }
}


//Method 4
class Solution {
    public boolean isValidBST(TreeNode root) {
        TreeNode prev = null;
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left != null) {
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr)
                    pred = pred.right;

                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    pred.right = null;
                    // Compare with previous node value
                    if (prev != null && prev.val >= curr.val) return false;
                    prev = curr;
                    curr = curr.right;
                }
            } else {
                // Compare with previous node value
                if (prev != null && prev.val >= curr.val) return false;
                prev = curr;
                curr = curr.right;
            }
        }

        return true;
    }
}
//by the use of morris


//Input: root = [2,1,3]
//Output: true
//Input: root = [5,1,4,null,null,3,6]
//Output: false
//Explanation: The root node's value is 5 but its right child's value is 4.
*/



/*
//Lowest Common Ansestor Of Binary Search Tree
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root.val<p.val && root.val<q.val) return lowestCommonAncestor(root.right,p,q);
        else if(root.val>p.val && root.val>q.val) return lowestCommonAncestor(root.left,p,q);
        else return root;
    }
}
//Input: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
//Output: 6
//Explanation: The LCA of nodes 2 and 8 is 6.
//Input: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
//Output: 2
//Explanation: The LCA of nodes 2 and 4 is 2, since a node can be a descendant of itself according to the LCA definition.
//Input: root = [2,1], p = 2, q = 1
//Output: 2
*/



/*
//Greater Search Tree to greater Sum tree
//Method 1        TC=O(N)  SC= O(N)
class Solution {
    public void inorder(TreeNode root, List<TreeNode> arr){
        if(root==null) return;
        inorder(root.left,arr);
        arr.add(root);
        inorder(root.right,arr);
    }
    public TreeNode bstToGst(TreeNode root) {
        List<TreeNode> arr = new ArrayList<>();
        inorder(root,arr);
        int n = arr.size();
        for(int i=n-2;i>=0;i--){
            arr.get(i).val += arr.get(i+1).val;
        }
        return root;
    }
}

//Method 2    //TC=0(n) SC=O(h)
class Solution{
    static int sum;
    public void reverseInorder(TreeNode root){
        if(root==null) return;
        reverseInorder(root.right);
        root.val += sum;
        sum = root.val;
        reverseInorder(root.left);

    }
    public TreeNode bstToGst(TreeNode root){
        sum = 0;
        reverseInorder(root);
        return root;
    }
}

//Input: root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
//Output: [30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
//Input: root = [0,null,1]
//Output: [1,null,1]
*/


/*
//Convert Sorted Array to Binary Search Tree
class Solution {
    public TreeNode helper(int[] arr, int lo, int hi){
        if(lo>hi) return null;
        int mid = (lo+hi)/2;
        TreeNode root = new TreeNode(arr[mid]);
        root.left = helper(arr,lo,mid-1);
        root.right = helper(arr,mid+1,hi);
        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        int n = nums.length;
        return helper(nums,0,n-1);
    }
}
//Input: nums = [-10,-3,0,5,9]
//Output: [0,-3,9,-10,null,5]
//Explanation: [0,-10,5,null,-3,null,9] is also accepted:
//Input: nums = [1,3]
//Output: [3,1]
//Explanation: [1,null,3] and [3,1] are both height-balanced BSTs.
*/


/*
//End Construct BST From Preorder Traversal
//Construct Binary Tree from Preorder and Inorder Traversal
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
*/


/*
//Construct Binary Seaarch Tree from Preorder Transversal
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

    public TreeNode bstFromPreorder(int[] preorder) {
        int n = preorder.length;
        int[] inorder = Arrays.copyOf(preorder,n);
        Arrays.sort(inorder);
        return helper(preorder, inorder, 0, n - 1, 0, n - 1);
    }
}
*/



//Inorder predecessor and successor for a given key in BST



/*
//Delete  node in BST (0,1,2, CHILDREN)
class Solution {
    public TreeNode iop(TreeNode root){
        TreeNode temp = root.left;
        while(temp.right!=null) temp = temp.right;
        return temp;
    }

    public TreeNode parent(TreeNode root, TreeNode pred){
        if(root.left==pred || root.right==pred) return root;
        TreeNode temp = root.left;
        while(temp.right!=pred) temp = temp.right;
        return temp;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null) return null;
        if(root.val==key){  //deletion
            //Case 1 : 0 child nodes
            if(root.left==null && root.right==null) return null;


                //Case 2 : 1 child node
            else if(root.left==null || root.right==null){
                if(root.left==null) return root.right;
                else return root.left;
            }

            //Case 3 : 2 child nodes
            else{
                TreeNode pred = iop(root);   //inorder precessor
                TreeNode predParent = parent(root,pred);
                if(root==predParent){
                    pred.right = root.right;
                    return pred;
                }
                predParent.right = pred.left;
                pred.left = root.left; pred.right = root.right;
                return pred;

            }
        }
        else if(root.val>key){     //LST will change
            root.left = deleteNode(root.left,key);
        }
        else{
            root.right = deleteNode(root.right,key);
        }
        return root;

    }
}

//Input: root = [5,3,6,2,4,null,7], key = 3
//Output: [5,4,6,2,null,null,7]
//Explanation: Given key to delete is 3. So we find the node with value 3 and delete it.
//One valid answer is [5,4,6,2,null,null,7], shown in the above BST.
//Please notice that another valid answer is [5,2,6,null,4,null,7] and it's also accepted.
//Input: root = [5,3,6,2,4,null,7], key = 0
//Output: [5,3,6,2,4,null,7]
//Explanation: The tree does not contain a node with value = 0.
//Input: root = [], key = 0
//Output: []
*/


/*
//Binary Tree Inorder Traversal
class Solution{
    public List<Integer> inorderTraversal(TreeNode root){
        List<Integer> ans = new ArrayList<>();
        TreeNode curr = root;
        while(curr!=null){
            if(curr.left!=null){    //left hai
                TreeNode pred = curr.left;
                while(pred.right!=null && pred.right!=curr)
                    pred = pred.right;
                if(pred.right==null){
                    pred.right = curr;
                    curr = curr.left;
                }
                else{   //pred.right = curr : Unlink
                    pred.right = null;
                    ans.add(curr.val);
                    curr = curr.right;
                }
            }
            else{   //left rahi hai
                ans.add(curr.val);
                curr = curr.right;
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

//FLatten Binary Tree to LinkedList
//Method 1
class Solution {
    public void preorder(TreeNode root, List<TreeNode> pre){
        if(root==null) return;
        pre.add(root);
        preorder(root.left,pre);
        preorder(root.right,pre);
    }
    public void flatten(TreeNode root) {
        List<TreeNode> pre = new ArrayList<>();
        preorder(root,pre);
        int n = pre.size();
        for(int i =0; i<n;i++){
            if(i!=n-1) pre.get(i).right = pre.get(i+1); //right is next one and last left shold not be null
            pre.get(i).left = null;
        }
    }
}


//Method 2
class Solution{
    public void flatten(TreeNode root){
        if(root==null) return;
        if(root.left==null && root.right==null) return ;   //check leaf node
        if(root==null) return;
        TreeNode lst = root.left;
        TreeNode rst = root.right;
        flatten(lst);
        flatten(rst);
        root.left = null;
        root.right = lst;
        TreeNode temp = root;     //temp taken root beacause root never be null
        while(temp.right!=null) temp = temp.right;
        temp.right = rst;
    }
}


//Method 3 -- by the use Morris Traversal     //TC=O(N)   SC = O(n)
class Solution{
    public void flatten(TreeNode root ){
        TreeNode curr = root;
        while(curr!=null){
            if(curr.left!=null){
                TreeNode r = curr.right;
                curr.right = curr.left;
                TreeNode pred = curr.left;
                while(pred.right!=null) pred = pred.right;
                pred.right = r;
                curr.left = null;
                curr = curr.right;
            }
            else{
                curr = curr.right;
            }
        }
    }
}
//Input: root = [1,2,5,3,4,null,6]
//Output: [1,null,2,null,3,null,4,null,5,null,6]
//Input: root = []
//Output: []
//Input: root = [0]
//Output: [0]
*/