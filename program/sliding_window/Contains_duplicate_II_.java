Problem no: 219
  Contains Duplicate 


import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // Set to store elements within the current sliding window of size k
        Set<Integer> window = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            // If the current element already exists in the window, we found a duplicate within distance k
            if (window.contains(nums[i])) {
                return true;
            }

            // Add the current element to the window
            window.add(nums[i]);

            // Maintain the window size: remove the element that is now more than k steps behind
            if (window.size() > k) {
                window.remove(nums[i - k]);
            }
        }

        return false;
    }
}



//output:
Example 1:
Input: nums = [1,2,3,1], k = 3
Output: true
  
Example 2:
Input: nums = [1,0,1,1], k = 1
Output: true
  
Example 3:
Input: nums = [1,2,3,1,2,3], k = 2
Output: false
