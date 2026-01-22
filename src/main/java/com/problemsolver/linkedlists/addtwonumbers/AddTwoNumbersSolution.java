package com.problemsolver.linkedlists.addtwonumbers;

/**
 * Add Two Numbers Problem (#2)
 *
 * <p>You are given two non-empty linked lists representing two non-negative integers. The digits
 * are stored in reverse order, and each of their nodes contains a single digit. Add the two
 * numbers and return the sum as a linked list.
 *
 * <p>You may assume the two numbers do not contain any leading zero, except the number 0 itself.
 *
 * <p>Approach: Use a dummy node pattern to simplify list construction. Iterate through both lists
 * simultaneously, adding corresponding digits along with any carry from the previous addition. For
 * each position, calculate the sum (digit1 + digit2 + carry), create a new node with sum % 10, and
 * update carry to sum / 10. Continue until both lists are exhausted and no carry remains.
 *
 * <p>Time Complexity: O(max(m, n)) where m is the length of l1 and n is the length of l2. We
 * iterate through both lists once, processing each node at most once.
 *
 * <p>Space Complexity: O(max(m, n)) for the result linked list. The space used is proportional to
 * the length of the longer input list plus potentially one extra node for a final carry.
 *
 * @author Bernardo J. R. Figueiredo
 */
public class AddTwoNumbersSolution {

  /**
   * Adds two numbers represented as linked lists and returns the result as a linked list.
   *
   * <p>The digits are stored in reverse order, meaning the least significant digit is at the head
   * of the list.
   *
   * <p>Time Complexity: O(max(m, n)) where m is the length of l1 and n is the length of l2
   *
   * <p>Space Complexity: O(max(m, n)) for the result linked list
   *
   * @param l1 the first linked list representing a number
   * @param l2 the second linked list representing a number
   * @return a linked list representing the sum of the two numbers
   * @throws IllegalArgumentException if either input list is null
   */
  public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
   
    if (l1 == null || l2 == null) {
      throw new IllegalArgumentException("Input linked lists cannot be null");
    }

    ListNode dummyNode = new ListNode(0);
    ListNode current = dummyNode;
    int carry = 0;

    while (l1 != null || l2 != null || carry != 0) {
      int sum = carry;
      if (l1 != null) {
        sum += l1.val();
        l1 = l1.next();
      }
      if (l2 != null) {
        sum += l2.val();
        l2 = l2.next();
      }
      current.setNext(new ListNode(sum % 10));
      current = current.next();
      carry = sum / 10;
    }
    return dummyNode.next();
  }
}
