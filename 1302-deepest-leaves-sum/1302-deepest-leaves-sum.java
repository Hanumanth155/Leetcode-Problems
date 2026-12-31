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
    public int deepestLeavesSum(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Deque<TreeNode> q = new ArrayDeque<>();
        if(root==null){
            return 0;
        }
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            ArrayList<Integer> row = new ArrayList<>();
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
        int res=0;
        List<Integer> temp = ans.get(ans.size()-1);
        for(int i : temp){
            res+=i;
        }
        return res;
    }
}