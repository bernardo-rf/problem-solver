package com.problemsolver;

import com.problemsolver.arrays.twosum.Solution;
import java.util.Arrays;
import java.util.logging.Logger;

public class Main {

  private static final Logger log = Logger.getLogger(Main.class.getName());

  private static final String MESSAGE_FORMAT = "Input: nums = %s, target = %d";
  private static final String OUTPUT_FORMAT = "Output: %s";

  public static void main(String[] args) {
    log.info("=== Problem Solver - LeetCode Solutions ===\n");

    runTwoSumExample();
  }

  private static void runTwoSumExample() {
    log.info("Problem: Two Sum (LeetCode #1)");
    log.info("-----------------------------------");

    Solution solution = new Solution();

    int[] nums1 = {2, 7, 11, 15};
    int target1 = 9;
    int[] result1 = solution.twoSum(nums1, target1);
    log.info(MESSAGE_FORMAT.formatted(Arrays.toString(nums1), target1));
    log.info(OUTPUT_FORMAT.formatted(Arrays.toString(result1)));

    int[] nums2 = {3, 2, 4};
    int target2 = 6;
    int[] result2 = solution.twoSum(nums2, target2);
    log.info(MESSAGE_FORMAT.formatted(Arrays.toString(nums2), target2));
    log.info(OUTPUT_FORMAT.formatted(Arrays.toString(result2)));

    int[] nums3 = {3, 3};
    int target3 = 6;
    int[] result3 = solution.twoSum(nums3, target3);
    log.info(MESSAGE_FORMAT.formatted(Arrays.toString(nums3), target3));
    log.info(OUTPUT_FORMAT.formatted(Arrays.toString(result3)));
  }
}
