package part2_composition_stack;

import java.util.LinkedList;

public class StackComposition<T> {
    private LinkedList<T> list;

    public StackComposition() {
        list = new LinkedList<>();
    }

    public void push(T item) {
        list.addLast(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return list.removeLast();
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return list.getLast();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "Stack[]";
        }

        StringBuilder sb = new StringBuilder("Stack[bottom -> ");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" <- top]");
        return sb.toString();
    }
}