package part1_inheritance_stack;

import java.util.LinkedList;

public class StackInheritance<T> extends LinkedList<T> {

    public void push(T item) {
        addLast(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return removeLast();
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return getLast();
    }

    public boolean isEmpty() {
        return super.isEmpty();
    }

    public int size() {
        return super.size();
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "Stack[]";
        }

        StringBuilder sb = new StringBuilder("Stack[bottom -> ");
        for (int i = 0; i < size(); i++) {
            sb.append(get(i));
            if (i < size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" <- top]");
        return sb.toString();
    }
}