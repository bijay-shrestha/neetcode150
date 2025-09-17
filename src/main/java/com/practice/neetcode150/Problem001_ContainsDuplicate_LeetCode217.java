package com.practice.neetcode150;

import java.util.HashSet;

/**
 *
 * Input: nums = [1,2,3,1]
 * Output: true
 *
 * Input: nums = [1,2,3,4]
 * Output: false
 *
 */
public class Problem001_ContainsDuplicate_LeetCode217 {
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 1};
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Test 1: " + containsDuplicate(nums1));
        System.out.println("Test 2: " + containsDuplicate(nums2));
    }

    public static boolean containsDuplicate(int[] nums){
        HashSet<Integer> seen = new HashSet<>();
        for (int num : nums){
            if(seen.contains(num)){
                return true;
            }
            seen.add(num);
        }
        return false;
    }
}
