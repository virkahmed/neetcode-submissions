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
// if (root is ca, and l/r is also ca, then return recAux(l/r)) if its ca and l/r isnt 
// then return root, else, return null
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return recurseAux(root, p, q);
    }
    private TreeNode recurseAux(TreeNode root, TreeNode p, TreeNode q) { 
       
        if (root.val < p.val && root.val < q.val) { 
            return recurseAux(root.right, p, q);

        }
        if (root.val > p.val && root.val > q.val) { 
            return recurseAux(root.left, p, q);

        }
        return root;

    }

    
}
