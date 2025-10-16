package project2;

/**
 * Project: Project2
 * Completion time: 4 hours (fill in the time it took you to write the program)
 *
 * Honor Code: “I pledge that I have neither given nor received help from anyone
 * other than the instructor or the TAs for all program components included here.”
 */

public class Driver {
    public static void main(String[] args) {
        Sequence<String> stringSequence = new Sequence<>(2);
        Sequence<Integer> integerSequence = new Sequence<>();

        integerSequence.append(10);
        integerSequence.append(20);
        integerSequence.append(30);
        System.out.println("Size: " + integerSequence.size());  // Should be 3
        System.out.println("First: " + integerSequence.get(0)); // Should be 10


        stringSequence.append("a");
        stringSequence.append("b");
        stringSequence.append("c");
        stringSequence.append("d");
        System.out.println("Size: " + stringSequence.size());  // Should be 4
        stringSequence.printElements();

        // Test 3: set() method
        integerSequence.set(1, 99);
        System.out.println("After set: " + integerSequence.get(1));  // Should be 99

        // Test 4: Out of bounds (should throw exception)
        try {
            integerSequence.get(10);  // Should crash
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        // Test 5: Different type (String)
        Sequence<String> names = new Sequence<>();
        names.append("Marcus");
        names.append("Julius");
        System.out.println(names.get(0));  // Should be "Marcus"
       
    }
}
