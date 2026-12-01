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

        // If tree is empty
        if (root == null) {
            return 0;
        }

        // Find left subtree depth
        int left = maxDepth(root.left);

        // Find right subtree depth
        int right = maxDepth(root.right);

        // Return maximum depth
        return 1 + Math.max(left, right);
    }
}
