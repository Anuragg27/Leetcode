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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // if booth are null
        if(p == null && q == null){
            return true;
        }
        // if only one is null
        if(p == null || q == null){
            return false;
        }

        // check for root nodes
        if(p.val != q.val){
            return false;
        }
        // check the structure first
        boolean leftSub = isSameTree(p.left, q.left);
        boolean rightSub = isSameTree(p.right, q.right);

        return leftSub && rightSub;
    }
}