
import part1_inheritance_stack.StackInheritance;
import part2_composition_stack.StackComposition;
import part3_inheritance_queue.QueueInheritance;
import part4_composition_queue.QueueComposition;

public class Main {
    public static void main(String[] args) {
        System.out.println(" STACK INHERITANCE ");
        StackInheritance<String> s1 = new StackInheritance<>();
        s1.push("A");
        s1.push("B");
        s1.push("C");
        System.out.println(s1);
        System.out.println("Pop: " + s1.pop());
        System.out.println("Peek: " + s1.peek());
        System.out.println("Size: " + s1.size());
        System.out.println("Empty? " + s1.isEmpty());

        System.out.println("\nSTACK COMPOSITION ");
        StackComposition<Integer> s2 = new StackComposition<>();
        s2.push(1);
        s2.push(2);
        s2.push(3);
        System.out.println(s2);
        System.out.println("Pop: " + s2.pop());
        System.out.println("Peek: " + s2.peek());
        System.out.println("Size: " + s2.size());
        System.out.println("Empty? " + s2.isEmpty());

        System.out.println("\nQUEUE INHERITANCE");
        QueueInheritance<String> q1 = new QueueInheritance<>();
        q1.enqueue("X");
        q1.enqueue("Y");
        q1.enqueue("Z");
        System.out.println(q1);
        System.out.println("Dequeue: " + q1.dequeue());
        System.out.println("Peek: " + q1.peek());
        System.out.println("Size: " + q1.size());
        System.out.println("Empty? " + q1.isEmpty());

        System.out.println("\n QUEUE COMPOSITION");
        QueueComposition<String> q2 = new QueueComposition<>();
        q2.enqueue("Cat");
        q2.enqueue("Dog");
        q2.enqueue("Bird");
        System.out.println(q2);
        System.out.println("Dequeue: " + q2.dequeue());
        System.out.println("Peek: " + q2.peek());
        System.out.println("Size: " + q2.size());
        System.out.println("Empty? " + q2.isEmpty());
    }
}