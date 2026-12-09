
class Solution {
    public void traversal(TreeNode root){
        if(root==null) return;
      TreeNode left=root.left;  
      TreeNode right=root.right;
      root.left=right;
      root.right=left;
      traversal(root.left);
      traversal(root.right);  
      
    }
    public TreeNode invertTree(TreeNode root) {
      traversal(root);
      return root;
    }
}