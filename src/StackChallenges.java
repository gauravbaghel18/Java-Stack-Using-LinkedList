/**
 * Solutions to additional DSA challenge problems using the custom Stack
 * implemented with a Singly Linked List.
 *
 * No Java Collection Framework classes or built-in Stack classes are used.
 *
 * @author Gaurav Kumar (@gauravbaghel18 - https://github.com/gauravbaghel18)
 */
public class StackChallenges {

    /**
     * Challenge 1: Reverse a String using the custom Stack.
     *
     * Approach:
     * - Push every character of the input string onto the Stack (as int).
     * - Pop characters one by one; LIFO order reverses the characters.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *
     * @param input the string to reverse
     * @return the reversed string (or null if input is null)
     */
    public static String reverseString(String input) {
        if (input == null) {
            return null;
        }

        Stack charStack = new Stack();
        for (int i = 0; i < input.length(); i++) {
            charStack.push(input.charAt(i));
        }

        char[] reversedChars = new char[input.length()];
        int index = 0;
        while (!charStack.isEmpty()) {
            reversedChars[index++] = (char) charStack.pop();
        }

        return new String(reversedChars);
    }

    /**
     * Challenge 2: Check whether a given string is a Palindrome using the custom Stack.
     *
     * Approach:
     * - Push all characters of the string onto the Stack.
     * - Pop characters while comparing them from left to right against the original string.
     * - If all characters match, the string is a palindrome.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *
     * @param input the string to check (case-sensitive)
     * @return true if input is a palindrome, false otherwise
     */
    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }

        Stack charStack = new Stack();
        for (int i = 0; i < input.length(); i++) {
            charStack.push(input.charAt(i));
        }

        for (int i = 0; i < input.length(); i++) {
            char poppedChar = (char) charStack.pop();
            if (input.charAt(i) != poppedChar) {
                return false;
            }
        }

        return true;
    }

    /**
     * Challenge 3: Reverse the elements of a Stack in-place using another Stack.
     *
     * Approach (using one auxiliary Stack):
     * - For each position i from 0 to n - 2:
     *   1. Pop the current top element and hold it in a variable (currentTop).
     *   2. Move the remaining (n - 1 - i) unsorted elements from the main stack
     *      to the auxiliary stack.
     *   3. Push currentTop back onto the main stack (now placed below the unsorted items).
     *   4. Move the (n - 1 - i) elements back from the auxiliary stack to the main stack.
     *
     * Time Complexity: O(n^2)
     * Space Complexity: O(n) for the single auxiliary Stack
     *
     * @param stack the Stack whose elements will be reversed in-place
     */
    public static void reverseStack(Stack stack) {
        if (stack == null || stack.size() <= 1) {
            return;
        }

        Stack auxStack = new Stack();
        int totalElements = stack.size();

        for (int i = 0; i < totalElements - 1; i++) {
            int currentTop = stack.pop();
            int elementsToMove = totalElements - 1 - i;

            for (int j = 0; j < elementsToMove; j++) {
                auxStack.push(stack.pop());
            }

            stack.push(currentTop);

            while (!auxStack.isEmpty()) {
                stack.push(auxStack.pop());
            }
        }
    }

    /**
     * Challenge 4: Find the middle element of a Stack implemented using a linked list.
     *
     * Approach (Slow and Fast Pointer):
     * - Start both 'slow' and 'fast' pointers at the top node.
     * - Move 'slow' by 1 node and 'fast' by 2 nodes while (fast != null && fast.next != null).
     *
     * Even-length behavior (Upper Middle):
     * - For an even number of elements (e.g., 4 elements: 40 -> 30 -> 20 -> 10 from top to bottom),
     *   there are two middle elements: 30 (lower middle, index 1) and 20 (upper middle, index 2).
     * - Because the loop continues while (fast != null && fast.next != null), 'slow' advances
     *   exactly (size / 2) steps from top and stops at index (size / 2), returning the
     *   UPPER MIDDLE element (20 in the example above).
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     *
     * @param stack the Stack to inspect (left unmodified)
     * @return the middle element, or -1 if the stack is null or empty
     */
    public static int findMiddle(Stack stack) {
        if (stack == null || stack.isEmpty()) {
            System.out.println("Stack is empty. No middle element.");
            return -1;
        }

        Node slow = stack.getTop();
        Node fast = stack.getTop();

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }

    /**
     * Runs sample tests for all four Stack challenge problems.
     */
    public static void runAllChallenges() {
        System.out.println("\n================ ADDITIONAL CHALLENGES ================");

        // Challenge 1: Reverse a String
        System.out.println("\n--- Challenge 1: Reverse a String ---");
        String word1 = "Hello";
        System.out.println("Input: " + word1);
        System.out.println("Output: " + reverseString(word1));

        String word2 = "DataStructures";
        System.out.println("Input: " + word2);
        System.out.println("Output: " + reverseString(word2));

        // Challenge 2: Palindrome Checker
        System.out.println("\n--- Challenge 2: Palindrome Checker ---");
        String pal1 = "madam";
        String pal2 = "hello";
        System.out.println(pal1 + " -> " + (isPalindrome(pal1) ? "Palindrome" : "Not a Palindrome"));
        System.out.println(pal2 + " -> " + (isPalindrome(pal2) ? "Palindrome" : "Not a Palindrome"));

        // Challenge 3: Reverse Stack Elements
        System.out.println("\n--- Challenge 3: Reverse Stack Elements ---");
        Stack stackToReverse = new Stack();
        stackToReverse.push(10);
        stackToReverse.push(20);
        stackToReverse.push(30);
        stackToReverse.push(40);
        System.out.print("Original ");
        stackToReverse.display();
        reverseStack(stackToReverse);
        System.out.print("Reversed ");
        stackToReverse.display();

        // Challenge 4: Find Middle Element
        System.out.println("\n--- Challenge 4: Find Middle Element ---");
        Stack oddStack = new Stack();
        oddStack.push(10);
        oddStack.push(20);
        oddStack.push(30);
        oddStack.push(40);
        oddStack.push(50);
        System.out.print("Odd-sized ");
        oddStack.display();
        System.out.println("Middle element (size = " + oddStack.size() + "): " + findMiddle(oddStack));

        Stack evenStack = new Stack();
        evenStack.push(10);
        evenStack.push(20);
        evenStack.push(30);
        evenStack.push(40);
        System.out.print("Even-sized ");
        evenStack.display();
        System.out.println("Upper middle element (size = " + evenStack.size() + "): " + findMiddle(evenStack));

        Stack emptyStack = new Stack();
        System.out.print("Empty stack check -> ");
        findMiddle(emptyStack);
    }

    public static void main(String[] args) {
        runAllChallenges();
    }
}
