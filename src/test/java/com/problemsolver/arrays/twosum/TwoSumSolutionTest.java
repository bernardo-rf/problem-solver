package com.problemsolver.arrays.twosum;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TwoSumSolutionTest {

  private TwoSumSolution solution;

  @BeforeEach
  void setUp() {
    solution = new TwoSumSolution();
  }

  @Test
  void testTwoSum_WithValidArray_ReturnsCorrectIndices() {
    int[] nums = {2, 7, 11, 15};
    int target = 9;

    int[] result = solution.twoSum(nums, target);

    assertArrayEquals(new int[] {0, 1}, result);
    assert nums[result[0]] + nums[result[1]] == target;
  }

  @Test
  void testTwoSum_WithDifferentNumbers_ReturnsCorrectIndices() {
    int[] nums = {3, 2, 4};
    int target = 6;

    int[] result = solution.twoSum(nums, target);

    assertArrayEquals(new int[] {1, 2}, result);
    assert nums[result[0]] + nums[result[1]] == target;
  }

  @Test
  void testTwoSum_WithDuplicateNumbers_ReturnsCorrectIndices() {
    int[] nums = {3, 3};
    int target = 6;

    int[] result = solution.twoSum(nums, target);

    assertArrayEquals(new int[] {0, 1}, result);
    assert nums[result[0]] + nums[result[1]] == target;
  }

  @Test
  void testTwoSum_WithNegativeNumbers_ReturnsCorrectIndices() {
    int[] nums = {-1, -2, -3, -4, -5};
    int target = -8;

    int[] result = solution.twoSum(nums, target);

    assertArrayEquals(new int[] {2, 4}, result);
    assert nums[result[0]] + nums[result[1]] == target;
  }

  @Test
  void testTwoSum_WithMixedPositiveAndNegative_ReturnsCorrectIndices() {
    int[] nums = {-10, 7, 19, 15};
    int target = 9;

    int[] result = solution.twoSum(nums, target);

    assertArrayEquals(new int[] {0, 2}, result);
    assert nums[result[0]] + nums[result[1]] == target;
  }

  @Test
  void testTwoSum_WithTwoElements_ReturnsCorrectIndices() {
    int[] nums = {1, 2};
    int target = 3;

    int[] result = solution.twoSum(nums, target);

    assertArrayEquals(new int[] {0, 1}, result);
    assert nums[result[0]] + nums[result[1]] == target;
  }

  @Test
  void testTwoSum_WithNullArray_ThrowsIllegalArgumentException() {
    int[] nums = null;
    int target = 9;

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> solution.twoSum(nums, target));
    assert exception.getMessage().contains("null");
  }

  @Test
  void testTwoSum_WithEmptyArray_ThrowsIllegalArgumentException() {
    int[] nums = {};
    int target = 9;

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> solution.twoSum(nums, target));
    assert exception.getMessage().contains("at least 2 elements");
  }

  @Test
  void testTwoSum_WithSingleElement_ThrowsIllegalArgumentException() {
    int[] nums = {5};
    int target = 9;

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> solution.twoSum(nums, target));
    assert exception.getMessage().contains("at least 2 elements");
  }

  @Test
  void testTwoSum_WithLargeArray_ReturnsCorrectIndices() {
    int[] nums = new int[1000];
    for (int i = 0; i < 1000; i++) {
      nums[i] = i;
    }
    int target = 1997;

    int[] result = solution.twoSum(nums, target);

    assert nums[result[0]] + nums[result[1]] == target;
  }
}
