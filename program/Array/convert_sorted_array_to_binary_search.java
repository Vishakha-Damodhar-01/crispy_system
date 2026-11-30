Problem no- 108
  Convert sorted array in binary search tree

  
class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return buildBST(nums, 0, nums.length - 1);
    }

    private TreeNode buildBST(int[] nums, int left, int right) {
        // Base case: when the subarray is empty
        if (left > right) {
            return null;
        }

        // Choose the middle element to ensure height balance
        // Using left + (right - left) / 2 prevents potential integer overflow
        int mid = left + (right - left) / 2;
        
        // Create the root node with the middle value
        TreeNode root = new TreeNode(nums[mid]);

        // Recursively build the left and right subtrees
        root.left = buildBST(nums, left, mid - 1);
        root.right = buildBST(nums, mid + 1, right);

        return root;
    }
}
