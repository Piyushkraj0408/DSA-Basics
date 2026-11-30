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
    public boolean isSymmetric(TreeNode root) {
        if(root == null)
        return false;
        return compare(root.right,root.left);

    }
    private boolean compare(TreeNode r1,TreeNode r2){
        if(r1==null && r2==null){
            return true;
        } else if(r1==null || r2==null || r1.val!=r2.val){
            return false;
        } else{
            return compare(r1.left,r2.right) && compare(r1.right,r2.left);
        }
    }
}