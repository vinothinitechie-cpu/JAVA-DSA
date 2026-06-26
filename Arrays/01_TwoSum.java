/*
Problem: Two Sum

Platform: LeetCode
Link: https://leetcode.com/problems/two-sum/

Difficulty: Easy

Approach:
Use a HashMap to store each number and its index.
For every element, check if the complement (target - current element)
already exists in the HashMap.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.HashMap;

class Solution {

    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}
