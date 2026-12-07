
class Solution {

    long min = Long.MAX_VALUE;
    long smin = Long.MAX_VALUE;

    public void traversal(TreeNode root) {

        if (root == null) return;

        if (root.val < min) {
            smin = min;
            min = root.val;
        }
        else if (root.val > min && root.val < smin) {
            smin = root.val;
        }

        traversal(root.left);
        traversal(root.right);
    }

    public int findSecondMinimumValue(TreeNode root) {

        traversal(root);

        return smin == Long.MAX_VALUE ? -1 : (int)smin;
    }
}
