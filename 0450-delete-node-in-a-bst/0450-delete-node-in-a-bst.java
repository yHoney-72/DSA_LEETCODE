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
    public TreeNode deleteNode(TreeNode root, int key) {
       return delete(root,key);
    }
    private TreeNode delete(TreeNode root, int key){
        if(root==null){
            return null;
        }
        if(root.val>key){
            root.left = delete(root.left,key);
        }else if(root.val<key){
            root.right = delete(root.right,key);
        }else{
            if(root.left==null){
                return root.right;
            }else if (root.right==null){
                return root.left;
            }else{
                int minNode = findMin(root.right);
                root.val = minNode;
                root.right = delete(root.right,minNode);
            }
        }
        return root;
    }
    private int findMin(TreeNode node){
        while(node.left!=null){
            node = node.left;
        }
        return node.val;
    }
}