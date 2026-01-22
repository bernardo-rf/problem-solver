package com.problemsolver.linkedlists.addtwonumbers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AddTwoNumbersSolutionTest {

  private AddTwoNumbersSolution solution;

  @BeforeEach
  void setUp() {
    solution = new AddTwoNumbersSolution();
  }

  @Test
  void testAddTwoNumbers_WithBasicCase_ReturnsCorrectResult() {
    ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
    ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));
    ListNode expected = new ListNode(7, new ListNode(0, new ListNode(8)));
    ListNode result = solution.addTwoNumbers(l1, l2);
    assertEquals(expected, result);
  }

  @Test
  void testAddTwoNumbers_WithZeros_ReturnsCorrectResult() {
    ListNode l1 = new ListNode(0);
    ListNode l2 = new ListNode(0);
    ListNode expected = new ListNode(0);
    ListNode result = solution.addTwoNumbers(l1, l2);
    assertEquals(expected, result);
  }

  @Test
  void testAddTwoNumbers_WithCarryOver_ReturnsCorrectResult() {
    ListNode l1 =
        new ListNode(
            9,
            new ListNode(
                9,
                new ListNode(
                    9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9)))))));
    ListNode l2 = new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9))));
    ListNode expected =
        new ListNode(
            8,
            new ListNode(
                9,
                new ListNode(
                    9,
                    new ListNode(
                        9, new ListNode(0, new ListNode(0, new ListNode(0, new ListNode(1))))))));
    ListNode result = solution.addTwoNumbers(l1, l2);
    assertEquals(expected, result);
  }

  @Test
  void testAddTwoNumbers_WithDifferentLengths_ReturnsCorrectResult() {
    ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
    ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4, new ListNode(1))));
    ListNode expected = new ListNode(7, new ListNode(0, new ListNode(8, new ListNode(1))));
    ListNode result = solution.addTwoNumbers(l1, l2);
    assertEquals(expected, result);
  }

  @Test
  void testAddTwoNumbers_WithSingleDigitCarry_ReturnsCorrectResult() {
    ListNode l1 = new ListNode(5);
    ListNode l2 = new ListNode(5);
    ListNode expected = new ListNode(0, new ListNode(1));
    ListNode result = solution.addTwoNumbers(l1, l2);
    assertEquals(expected, result);
  }

  @Test
  void testAddTwoNumbers_WithFirstListLonger_ReturnsCorrectResult() {
    ListNode l1 = new ListNode(1, new ListNode(8));
    ListNode l2 = new ListNode(0);
    ListNode expected = new ListNode(1, new ListNode(8));
    ListNode result = solution.addTwoNumbers(l1, l2);
    assertEquals(expected, result);
  }

  @Test
  void testAddTwoNumbers_WithSecondListLonger_ReturnsCorrectResult() {
    ListNode l1 = new ListNode(0);
    ListNode l2 = new ListNode(1, new ListNode(8));
    ListNode expected = new ListNode(1, new ListNode(8));
    ListNode result = solution.addTwoNumbers(l1, l2);
    assertEquals(expected, result);
  }

  @Test
  void testAddTwoNumbers_WithNullFirstList_ThrowsIllegalArgumentException() {
    ListNode l1 = null;
    ListNode l2 = new ListNode(5);

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> solution.addTwoNumbers(l1, l2));
    assertEquals("Input linked lists cannot be null", exception.getMessage());
  }

  @Test
  void testAddTwoNumbers_WithNullSecondList_ThrowsIllegalArgumentException() {
    ListNode l1 = new ListNode(5);
    ListNode l2 = null;

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> solution.addTwoNumbers(l1, l2));
    assertEquals("Input linked lists cannot be null", exception.getMessage());
  }

  @Test
  void testAddTwoNumbers_WithBothNullLists_ThrowsIllegalArgumentException() {
    ListNode l1 = null;
    ListNode l2 = null;

    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> solution.addTwoNumbers(l1, l2));
    assertEquals("Input linked lists cannot be null", exception.getMessage());
  }
}
