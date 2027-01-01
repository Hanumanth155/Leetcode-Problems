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
    public int minDepth(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        if(root==null){
            return 0;
        }
        q.offer(root);
        int level=0;
        while(!q.isEmpty()){
            level++;
            int n = q.size();
            for(int i=0;i<n;i++){
                TreeNode first = q.poll();
                if(first.left!=null){
                    q.offer(first.left);
                }
                if(first.right!=null){
                    q.offer(first.right);
                }
                if(first.left==null&&first.right==null){
                    return level;
                }
            }
        }
        return 0;
    }
}