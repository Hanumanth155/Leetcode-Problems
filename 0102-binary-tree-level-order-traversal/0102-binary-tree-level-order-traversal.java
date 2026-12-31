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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        if(root==null){
            return ans;
        }
        q.offer(root);
        while(!q.isEmpty()){
            List<Integer> row = new ArrayList<>();
            int n = q.size();
            for(int i=0;i<n;i++){
                TreeNode first = q.poll();
                row.add(first.val);
                if(first.left!=null){
                    q.offer(first.left);
                }
                if(first.right!=null){
                    q.offer(first.right);
                }
            }
            ans.add(row);
        }
        return ans;
    }
}