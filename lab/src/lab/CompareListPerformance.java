package lab;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

public class CompareListPerformance {
    public static void main(String[] args) {
        int N = 100000;
        int TEST = 10000;
        Random rand = new Random();

        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        // ---------- Test 1: Add ----------
        long start = System.nanoTime();
        for (int i = 0; i < N; i++) arrayList.add(i);
        long end = System.nanoTime();
        System.out.println("ArrayList add: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < N; i++) linkedList.add(i);
        end = System.nanoTime();
        System.out.println("LinkedList add: " + (end - start) + " ns");

        // ---------- Test 2: Random Access ----------
        start = System.nanoTime();
        for (int i = 0; i < TEST; i++) {
            int index = rand.nextInt(N);
            arrayList.get(index);
        }
        end = System.nanoTime();
        System.out.println("ArrayList get: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < TEST; i++) {
            int index = rand.nextInt(N);
            linkedList.get(index);
        }
        end = System.nanoTime();
        System.out.println("LinkedList get: " + (end - start) + " ns");

        // ---------- Test 3: Insert at beginning ----------
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) arrayList.add(0, i);
        end = System.nanoTime();
        System.out.println("ArrayList insert at beginning: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) linkedList.addFirst(i);
        end = System.nanoTime();
        System.out.println("LinkedList insert at beginning: " + (end - start) + " ns");

        // ---------- Test 4: Remove at middle ----------
        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) arrayList.remove(arrayList.size()/2);
        end = System.nanoTime();
        System.out.println("ArrayList remove middle: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) linkedList.remove(linkedList.size()/2);
        end = System.nanoTime();
        System.out.println("LinkedList remove middle: " + (end - start) + " ns");
    }
}

