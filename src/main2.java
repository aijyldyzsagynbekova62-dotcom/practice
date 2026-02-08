import java.util.ArrayDeque;
import java.util.HashSet;

public class main2 {
    public static void main(String[] args) {
        System.out.println("TASK10: Case-Insensitive Unique Words");
        String[] words = {"Apple", "apple", "APPLE"};

        HashSet<String> set = new HashSet<>();

        for (String word : words) {
            set.add(word.toLowerCase());
        }

        System.out.println(set);

        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println("TASK 11 — peek");
        deque.offer(1);
        deque.offer(2);
        deque.offer(3);
        System.out.println(deque.peek());
        deque.clear();

        System.out.println("TASK 12 — peekFirst");
        deque.offer(10);
        deque.offer(20);
        System.out.println(deque.peekFirst());
        deque.clear();

        System.out.println("TASK 13 — peekLast");
        deque.offer(5);
        deque.offer(6);
        System.out.println(deque.peekLast());
        deque.clear();

        System.out.println("TASK 14 — poll");
        deque.offer(7);
        deque.offer(8);
        System.out.println(deque.poll());
        System.out.println(deque);
        deque.clear();

        System.out.println("TASK 15 — poll loop");
        deque.offer(1);
        deque.offer(2);
        deque.offer(3);

        while (deque.peek() != null) {
            System.out.println(deque.poll());
        }

        System.out.println("TASK 16 — peek empty");
        System.out.println(deque.peek());
        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());

        System.out.println("TASK 17 — getFirst");
        deque.offer(99);
        System.out.println(deque.getFirst());
        deque.clear();

        System.out.println("TASK 18 — getFirst empty");

        try {
            System.out.println(deque.getFirst());
        } catch (Exception e) {
            System.out.println("Exception thrown");
        }

        System.out.println("TASK 19 — peek vs poll");
        deque.offer(100);
        deque.offer(200);

        System.out.println("peek = " + deque.peek());
        System.out.println("after peek = " + deque);

        System.out.println("poll = " + deque.poll());
        System.out.println("after poll = " + deque);
        deque.clear();

        System.out.println("TASK 20 — first & last");
        deque.offer(3);
        deque.offer(4);
        deque.offer(5);

        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());

    }
}