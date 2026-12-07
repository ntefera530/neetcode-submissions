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
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        return dfs(preorder, inorder, 0, 0, inorder.length - 1);
    }

    public TreeNode dfs(int[] preorder, int[] inorder, int preorderStart, int inorderStart, int inorderEnd){
        if(inorderStart > inorderEnd){
            return null;
        }

        TreeNode cur = new TreeNode(preorder[preorderStart]);
        int inorderSplit = -1;

        for(int i = 0; i < inorder.length; i++){
            if(inorder[i] == preorder[preorderStart]){
                inorderSplit = i;
            }
        }

        int leftOfSplit = inorderSplit - inorderStart; 

        cur.left  = dfs(preorder, inorder, preorderStart + 1, inorderStart, inorderSplit - 1);
        cur.right = dfs(preorder, inorder, preorderStart + leftOfSplit + 1, inorderSplit + 1, inorderEnd);

        return cur;
    }
}
