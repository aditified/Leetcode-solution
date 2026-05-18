import java.util.*;

class Solution {

    // Approach 1: Boyer-Moore Voting Algorithm
    public int majorityElementBM(int[] nums) {
        int candidate = nums[0];
        int count = 1;

        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }

    // Approach 2: Sorting
    public int majorityElementSort(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length / 2];
    }

    public static void main(String[] args) {
        int[] nums = {3, 2, 3};
        Solution sol = new Solution();

        System.out.println(sol.majorityElementBM(nums));
        System.out.println(sol.majorityElementSort(nums));
    }
}
