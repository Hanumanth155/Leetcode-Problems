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
    public int findBottomLeftValue(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        int left=0;
        q.offer(root);
        while(!q.isEmpty()){
           int n=q.size();
           for(int i=0;i<n;i++){
            TreeNode first = q.poll();
            if(i==0){
                left=first.val;
            }
            if(first.left!=null){
                q.offer(first.left);
            }
            if(first.right!=null){
                q.offer(first.right);
            }
           } 
        }
        return left;

    }
}