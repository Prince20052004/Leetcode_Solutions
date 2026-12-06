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
    public int maxDepth(TreeNode root) {
        if(root==null){
            return 0;
        }
        Queue<TreeNode> queue=new LinkedList<>();
        queue.add(root);
        int level=0;
        while(!queue.isEmpty()){
            int nodes=queue.size();
            while(nodes>0){
                TreeNode ele=queue.poll();
                if(ele.left!=null)
                    queue.add(ele.left);
                if(ele.right!=null)
                    queue.add(ele.right);
                nodes--;
            }
            level++;
        }
        return level;
    }
}