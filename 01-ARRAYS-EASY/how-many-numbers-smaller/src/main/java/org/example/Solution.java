package org.example;

import java.util.Arrays;
import java.util.HashMap;
// problem link: https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number
class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {

        int[] sortedNumbers = nums.clone();
        Arrays.sort(sortedNumbers);

        HashMap<Integer, Integer> hashMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (hashMap.containsKey(sortedNumbers[i]))
                continue;
            hashMap.put(sortedNumbers[i], i);
        }
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i] = hashMap.get(nums[i]);
        }
        return ans;
    }
    void main(){
        int [] nums = {8,1,2,2,3};
        int[] result = smallerNumbersThanCurrent(nums);
        System.out.println(Arrays.toString(result));
    }
}