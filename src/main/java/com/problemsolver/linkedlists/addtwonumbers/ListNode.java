package com.problemsolver.linkedlists.addtwonumbers;

/**
 * Represents a node in a singly-linked list.
 *
 * <p>Each node contains an integer value and a reference to the next node in the list.
 *
 * @author Bernardo J. R. Figueiredo
 */
public class ListNode {
  private int val;
  private ListNode next;

  public ListNode() {
    this.val = 0;
    this.next = null;
  }

  public ListNode(int val) {
    this.val = val;
    this.next = null;
  }

  public ListNode(int val, ListNode next) {
    this.val = val;
    this.next = next;
  }

  public int val() {
    return val;
  }

  public ListNode next() {
    return next;
  }

  public void setNext(ListNode next) {
    this.next = next;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }
    ListNode listNode = (ListNode) obj;
    if (val != listNode.val) {
      return false;
    }
    if (next == null && listNode.next == null) {
      return true;
    }
    if (next == null || listNode.next == null) {
      return false;
    }
    return next.equals(listNode.next);
  }

  @Override
  public int hashCode() {
    int result = val;
    result = 31 * result + (next != null ? next.hashCode() : 0);
    return result;
  }
}
