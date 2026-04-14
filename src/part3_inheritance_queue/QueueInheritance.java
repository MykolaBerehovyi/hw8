package part3_inheritance_queue;

import java.util.LinkedList;

public class QueueInheritance<T> extends LinkedList<T> {

    public void enqueue(T item) {
        addLast(item);
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return removeFirst();
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return getFirst();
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
            return "Queue[]";
        }

        StringBuilder sb = new StringBuilder("Queue[front -> ");
        for (int i = 0; i < size(); i++) {
            sb.append(get(i));
            if (i < size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" <- back]");
        return sb.toString();
    }
}