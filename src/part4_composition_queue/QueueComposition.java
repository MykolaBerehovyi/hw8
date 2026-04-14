package part4_composition_queue;

import java.util.LinkedList;

public class QueueComposition<T> {
    private LinkedList<T> list;

    public QueueComposition() {
        list = new LinkedList<>();
    }

    public void enqueue(T item) {
        list.addLast(item);
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return list.removeFirst();
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return list.getFirst();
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
            return "Queue[]";
        }

        StringBuilder sb = new StringBuilder("Queue[front -> ");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(" <- back]");
        return sb.toString();
    }
}