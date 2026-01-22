package com.problemsolver.arrays.twosum;

import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum Problem (#1)
 *
 * <p>Given an array of integers nums and an integer target, return indices of the two numbers such
 * that they add up to target.
 *
 * <p>You may assume that each input would have exactly one solution, and you may not use the same
 * element twice.
 *
 * <p>You can return the answer in any order.
 *
 * <p>Approach: Use a HashMap to store complements as we iterate through the array. For each number,
 * check if its complement (target - current number) exists in the map. If found, return the
 * indices. Otherwise, store the current number and its index in the map.
 *
 * <p>Time Complexity: O(n) where n is the array length
 *
 * <p>Space Complexity: O(n) for the HashMap
 *
 * @author Bernardo J. R. Figueiredo
 */
public class TwoSumSolution {

  public int[] twoSum(int[] nums, int target) {
    if (nums == null) {
      throw new IllegalArgumentException("Input array cannot be null");
    }

    if (nums.length < 2) {
      throw new IllegalArgumentException(
          "Input array must contain at least 2 elements, but got %d".formatted(nums.length));
    }

    Map<Integer, Integer> complementMap = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      int complement = target - nums[i];

      if (complementMap.containsKey(complement)) {
        return new int[] {complementMap.get(complement), i};
      }

      complementMap.put(nums[i], i);
    }

    throw new IllegalStateException("No solution found for target %d in array".formatted(target));
  }
}
