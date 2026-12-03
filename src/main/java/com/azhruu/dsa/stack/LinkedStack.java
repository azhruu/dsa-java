package com.azhruu.dsa.stack;

import java.util.Objects;

/** Generic stack on singly linked nodes. LIFO order, no fixed capacity. */
public class LinkedStack<T> {

    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size;

    public void push(T value) {
        top = new Node<>(value, top);
        size++;
    }

    public T pop() {
        if (isEmpty()) throw new IllegalStateException("stack is empty");
        T value = top.value;
        top = top.next;
        size--;
        return value;
    }

    public T peek() {
        if (isEmpty()) throw new IllegalStateException("stack is empty");
        return top.value;
    }

    /** True when the value is anywhere in the stack; a linear scan, O(n). */
    public boolean contains(T value) {
        Objects.requireNonNull(value, "value must not be null");
        for (Node<T> cur = top; cur != null; cur = cur.next) {
            if (value.equals(cur.value)) return true;
        }
        return false;
    }

    /** Empty the stack, dropping every node so it can be collected. */
    public void clear() {
        top = null;
        size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("top -> ");
        Node<T> cur = top;
        while (cur != null) {
            sb.append(cur.value);
            if (cur.next != null) sb.append(" | ");
            cur = cur.next;
        }
        return sb.toString();
    }
}
