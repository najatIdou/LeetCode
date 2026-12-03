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
    public List<Double> averageOfLevels(TreeNode root) {
        Double sum=0.0;
        List<Double> list = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        TreeNode node = new TreeNode();
        while (!queue.isEmpty()) {
          sum=0.0;
          int size = queue.size();
          for (int i = 0; i < size; i++){
              node=queue.poll();
              sum+=node.val;
              if (node.left != null) queue.add(node.left);
              if (node.right != null) queue.add(node.right);
          }
          list.add(sum/size);
        }
        return list;
    }
}