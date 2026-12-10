
import java.io.File;
import java.io.PrintWriter;
import java.util.*;

public class PriorityQueuePerformance {

    private static final int[] SIZES = {100, 250, 500, 750, 1000};
    private static final int TRIALS = 3;

    private static final Comparator<Entry> ORDER =
            Comparator.comparingInt((Entry e) -> e.severity.ordinal())
                    .thenComparingLong(e -> e.sequence);

    private static class Entry {
        IncidentSeverity severity;
        long sequence;

        Entry(IncidentSeverity severity, long sequence) {
            this.severity = severity;
            this.sequence = sequence;
        }
    }

    private static List<Entry> createData(int size, int trial) {
        Random random = new Random(42 + trial);
        List<Entry> data = new ArrayList<>();

        IncidentSeverity[] values = IncidentSeverity.values();

        for (int i = 0; i < size; i++) {
            data.add(new Entry(
                    values[random.nextInt(values.length)], i));
        }

        return data;
    }

    private static long priorityQueueInsert(List<Entry> data) {
        PriorityQueue<Entry> queue = new PriorityQueue<>(ORDER);

        long start = System.nanoTime();

        for (Entry entry : data) {
            queue.offer(entry);
        }

        return System.nanoTime() - start;
    }

    private static long arrayListInsert(List<Entry> data) {
        List<Entry> list = new ArrayList<>();

        long start = System.nanoTime();

        for (Entry entry : data) {
            list.add(entry);
        }

        return System.nanoTime() - start;
    }

    private static long priorityQueuePeek(List<Entry> data) {
        PriorityQueue<Entry> queue = new PriorityQueue<>(ORDER);
        queue.addAll(data);

        long start = System.nanoTime();

        for (int i = 0; i < 1000; i++) {
            queue.peek();
        }

        return System.nanoTime() - start;
    }

    private static long arrayListPeek(List<Entry> data) {
        List<Entry> list = new ArrayList<>(data);

        long start = System.nanoTime();

        for (int i = 0; i < 1000; i++) {
            Entry best = null;

            for (Entry entry : list) {
                if (best == null || ORDER.compare(entry, best) < 0) {
                    best = entry;
                }
            }
        }

        return System.nanoTime() - start;
    }

    private static long priorityQueueRemoval(List<Entry> data) {
        PriorityQueue<Entry> queue = new PriorityQueue<>(ORDER);
        queue.addAll(data);

        long start = System.nanoTime();

        while (!queue.isEmpty()) {
            queue.poll();
        }

        return System.nanoTime() - start;
    }

    private static long arrayListRemoval(List<Entry> data) {
        List<Entry> list = new ArrayList<>(data);

        long start = System.nanoTime();

        while (!list.isEmpty()) {
            int bestIndex = 0;

            for (int i = 1; i < list.size(); i++) {
                if (ORDER.compare(list.get(i), list.get(bestIndex)) < 0) {
                    bestIndex = i;
                }
            }

            list.remove(bestIndex);
        }

        return System.nanoTime() - start;
    }

    private static long priorityQueueFull(List<Entry> data) {
        PriorityQueue<Entry> queue = new PriorityQueue<>(ORDER);

        long start = System.nanoTime();

        for (Entry entry : data) {
            queue.offer(entry);
        }

        queue.peek();

        while (!queue.isEmpty()) {
            queue.poll();
        }

        return System.nanoTime() - start;
    }

    private static long arrayListFull(List<Entry> data) {
        List<Entry> list = new ArrayList<>();

        long start = System.nanoTime();

        list.addAll(data);

        Entry best = null;
        for (Entry entry : list) {
            if (best == null || ORDER.compare(entry, best) < 0) {
                best = entry;
            }
        }

        while (!list.isEmpty()) {
            int bestIndex = 0;

            for (int i = 1; i < list.size(); i++) {
                if (ORDER.compare(list.get(i), list.get(bestIndex)) < 0) {
                    bestIndex = i;
                }
            }

            list.remove(bestIndex);
        }

        return System.nanoTime() - start;
    }

    public static void main(String[] args) throws Exception {

        File directory = new File("docs");
        directory.mkdirs();

        File output = new File(
                directory,
                "CyberTrack_Priority_Performance.csv"
        );

        try (PrintWriter writer = new PrintWriter(output)) {

            writer.println(
                    "Algorithm,Operation,Size,Trial,Time(ns)"
            );

            for (int size : SIZES) {
                for (int trial = 1; trial <= TRIALS; trial++) {

                    List<Entry> data = createData(size, trial);

                    writer.println("PriorityQueue,Insertion," + size
                            + "," + trial + ","
                            + priorityQueueInsert(data));

                    writer.println("ArrayList,Insertion," + size
                            + "," + trial + ","
                            + arrayListInsert(data));

                    writer.println("PriorityQueue,Peek1000," + size
                            + "," + trial + ","
                            + priorityQueuePeek(data));

                    writer.println("ArrayList,Peek1000," + size
                            + "," + trial + ","
                            + arrayListPeek(data));

                    writer.println("PriorityQueue,Removal," + size
                            + "," + trial + ","
                            + priorityQueueRemoval(data));

                    writer.println("ArrayList,Removal," + size
                            + "," + trial + ","
                            + arrayListRemoval(data));

                    writer.println("PriorityQueue,FullWorkload," + size
                            + "," + trial + ","
                            + priorityQueueFull(data));

                    writer.println("ArrayList,FullWorkload," + size
                            + "," + trial + ","
                            + arrayListFull(data));
                }
            }
        }

        System.out.println("Performance results saved to: "
                + output.getAbsolutePath());
    }
}
