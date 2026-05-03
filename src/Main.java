import java.util.Random;

public class Main {
    public static void main(String[] args) {
        testHashTable();
        System.out.println();
        testBST();
    }

    private static void testHashTable() {
        System.out.println("=== MyHashTable test ===");

        MyHashTable<MyTestingClass, Student> table = new MyHashTable<>(11);
        Random random = new Random();

        for (int i = 0; i < 10000; i++) {
            int id = random.nextInt(100000);
            String name = "Name" + random.nextInt(100000);

            MyTestingClass key = new MyTestingClass(id, name);
            Student student = new Student("Student" + i, 18 + random.nextInt(10));

            table.put(key, student);
        }

        System.out.println("Total elements: " + table.getSize());
        table.printBucketSizes();
    }

    private static void testBST() {
        System.out.println("=== BST test ===");

        BST<Integer, String> tree = new BST<>();

        tree.put(5, "A");
        tree.put(3, "B");
        tree.put(7, "C");
        tree.put(2, "D");
        tree.put(4, "E");
        tree.put(6, "F");
        tree.put(8, "G");

        System.out.println("Tree size: " + tree.size());
        System.out.println("Value for key 4: " + tree.get(4));

        System.out.println("In-order traversal:");

        for (BST.Entry<Integer, String> elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }

        tree.delete(7);

        System.out.println("After deleting key 7:");
        for (BST.Entry<Integer, String> elem : tree) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}