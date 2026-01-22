package com.problemsolver;

import com.problemsolver.arrays.twosum.TwoSumSolution;
import com.problemsolver.linkedlists.addtwonumbers.AddTwoNumbersSolution;
import com.problemsolver.linkedlists.addtwonumbers.ListNode;
import com.problemsolver.utils.ListNodeUtils;
import java.util.Arrays;
import java.util.logging.Logger;

public class Main {

  private static final Logger log = Logger.getLogger(Main.class.getName());

  private static final String MESSAGE_FORMAT = "Input: nums = %s, target = %d";
  private static final String OUTPUT_FORMAT = "Output: %s";
  private static final String LINKED_LIST_INPUT_FORMAT = "Input: l1 = %s, l2 = %s";

  public static void main(String[] args) {
    log.info("=== Problem Solver - LeetCode Solutions ===\n");

    runTwoSumExample();
    runAddTwoNumbersExample();
  }

  private static void runTwoSumExample() {
    log.info("Problem: Two Sum (LeetCode #1)");
    log.info("-----------------------------------");

    TwoSumSolution solution = new TwoSumSolution();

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

  private static void runAddTwoNumbersExample() {

    log.info("Problem: Add Two Numbers (#2)");
    log.info("-----------------------------------");

    AddTwoNumbersSolution solution = new AddTwoNumbersSolution();

    ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
    ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
    ListNode result = solution.addTwoNumbers(l1, l2);
    log.info(
        LINKED_LIST_INPUT_FORMAT.formatted(ListNodeUtils.toString(l1), ListNodeUtils.toString(l2)));
    log.info(OUTPUT_FORMAT.formatted(ListNodeUtils.toString(result)));
  }
}
