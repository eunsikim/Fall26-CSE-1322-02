import java.util.LinkedList;
import java.util.Stack;
import java.util.ArrayDeque; // Queue
import java.util.HashMap;
import java.util.TreeMap;

public class data_structures{
    public static void print_linkedlist(LinkedList<Integer> numbers){
        System.out.println("Printing List...");
        for(int x : numbers){
            System.out.print(x + ", ");
        }
        System.out.println();
    }

    public static void print_stack(Stack<String> strings){
        System.out.println("Printing Stack...");

        while(!strings.isEmpty()){
            System.out.println(strings.pop());
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Linked Lists
        LinkedList<Integer> my_numbers = new LinkedList<>();

        // Stacks
        Stack<String> my_strings = new Stack<>();

        // Queue
        ArrayDeque<Character> my_chars = new ArrayDeque<>();

        // Adding values
        my_numbers.add(3); // Add last
        my_numbers.add(6); // Add last
        my_numbers.add(0, 1); // Add by Index
        my_numbers.add(3, 8);

        my_strings.push("A");
        my_strings.push("B");
        my_strings.push("C");

        my_chars.

        System.out.println(my_strings.peek());

        // print_stack(my_strings);

        print_linkedlist(my_numbers);
        
        // Updating values
        my_numbers.set(2, 60); // Update By index

        print_linkedlist(my_numbers);

        my_strings.setElementAt("D", 0);
        // System.out.println(my_strings.pop());
        print_stack(my_strings);
        // Deleting values
        my_numbers.remove(0);
        print_linkedlist(my_numbers);

        // System.out.println(my_strings.pop());
    }
}