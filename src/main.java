import java.util.Arrays;
import java.util.HashSet;

public class main {
    public static void main(String[] args) {

        System.out.println("TASK: UNIQUE INTEGERS");
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(4);
        set.add(4);
        set.add(5);
        System.out.println(set);

        System.out.println("TASK2: CHECK MEMBERSHIP");
        HashSet<String> users = new HashSet<>();
        users.add("Aibek");
        users.add("Meerim");
        users.add("Alice");
        String nameToCheck = "Nurbek";
        boolean exists1 = users.contains(nameToCheck);
        System.out.println("Check Aibek: " + nameToCheck + " " + exists1);

        System.out.println("TASK3: SET SIZE & EMPTINESS");
        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println("Size: " + numbers.size());
        numbers.clear();
        System.out.println("Empty:" + numbers.isEmpty());

        System.out.println("TASKS4: REMOVE ELEMENTS");
        HashSet<String> userName = new HashSet<>();

        userName.add("Anna");
        userName.add("Emma");
        userName.add("Nick");
        userName.add("Kate");

        boolean removed = userName.remove("Anna");

        System.out.println("Deleted? " + removed);
        System.out.println(userName);

        System.out.println("TASK5: BULK ADD");
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        set1.add(1);
        set1.add(2);

        set2.add(2);
        set2.add(4);
        set2.add(6);
        set1.addAll(set2);
        System.out.println(set1);

        System.out.println("TASK6: BULK REMOVE");
        HashSet<Integer> A = new HashSet<>(Arrays.asList(1, 3, 5, 7));
        HashSet<Integer> B = new HashSet<>(Arrays.asList(1, 2, 5));
        A.removeAll(B);
        System.out.println(A);

        System.out.println("TASK7  RETAIN COMMON");
        HashSet<Integer> X = new HashSet<>(Arrays.asList(1, 3, 5, 8));
        HashSet<Integer> Y = new HashSet<>(Arrays.asList(1, 2, 5));
        X.retainAll(Y);

        System.out.println(X);

        System.out.println("TASK8: CONTAINS ALL");

        HashSet<Integer> D = new HashSet<>(Arrays.asList(1, 3, 5));
        HashSet<Integer> C = new HashSet<>(Arrays.asList(1, 3, 5, 8));

        if (D.containsAll(C)) {
            System.out.println("D contains all elements of C");
        } else {
            System.out.println("D does not contain all elements of C");

            System.out.println("TASK9: DEDUPLICATE WORDS");

            String sentence = "java is easy and java is powerful";

            String[] words = sentence.split(" ");

            HashSet<String> uniqueWords = new HashSet<>(Arrays.asList(words));

            System.out.println(uniqueWords);

        }
        }
    }

