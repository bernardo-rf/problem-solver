package com.problemsolver.utils;

import com.problemsolver.linkedlists.addtwonumbers.ListNode;
import lombok.NoArgsConstructor;

/**
 * Utility methods for working with ListNode objects.
 *
 * @author Bernardo J. R. Figueiredo
 */
@NoArgsConstructor
public final class ListNodeUtils {

  /**
   * Converts a linked list to a string representation.
   *
   * @param head the head of the linked list
   * @return a string representation like "[2,4,3]" or "[]" if null
   */
  public static String toString(ListNode head) {
    if (head == null) {
      return "[]";
    }
    StringBuilder sb = new StringBuilder("[");
    ListNode current = head;
    while (current != null) {
      sb.append(current.val());
      if (current.next() != null) {
        sb.append(",");
      }
      current = current.next();
    }
    sb.append("]");
    return sb.toString();
  }
}
