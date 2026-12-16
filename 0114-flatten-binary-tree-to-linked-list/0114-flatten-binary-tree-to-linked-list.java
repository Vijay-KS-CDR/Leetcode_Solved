/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    /*TreeNode prev;
    void solve(TreeNode root){
        if(root==null) return ;
        solve(root.right);
        solve(root.left);
        root.right = prev;
        root.left = null;
        prev = root;
    }*/
    void solve(TreeNode root, ArrayList<TreeNode>lst){
        if(root == null) return;
        lst.add(root);
        solve(root.left,lst);
        solve(root.right,lst);
    }
    public void flatten(TreeNode root) {
        //prev = null;
        ArrayList<TreeNode> lst = new ArrayList<>();
        solve(root,lst);
        for(int i=1;i<lst.size();i++){
            root.left = null;
            root.right = lst.get(i);
            root = root.right;
        }
    }
}