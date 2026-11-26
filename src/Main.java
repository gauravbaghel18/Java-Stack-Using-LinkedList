/**
 * Driver class to demonstrate and verify all required Stack operations
 * and additional DSA challenges.
 *
 * @author Gaurav Kumar (@gauravbaghel18 - https://github.com/gauravbaghel18)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("===== STACK USING SINGLY LINKED LIST =====");

        Stack stack = new Stack();

        // 1. push(10)
        System.out.println("\nOperation: push(10)");
        stack.push(10);
        System.out.println("Pushed 10 onto the stack.");

        // 2. push(20)
        System.out.println("\nOperation: push(20)");
        stack.push(20);
        System.out.println("Pushed 20 onto the stack.");

        // 3. push(30)
        System.out.println("\nOperation: push(30)");
        stack.push(30);
        System.out.println("Pushed 30 onto the stack.");

        // 4. display()
        System.out.println("\nOperation: display()");
        stack.display();

        // 5. peek()
        System.out.println("\nOperation: peek()");
        System.out.println("Top element: " + stack.peek());

        // 6. pop()
        System.out.println("\nOperation: pop()");
        System.out.println("Popped element: " + stack.pop());

        // 7. display()
        System.out.println("\nOperation: display()");
        stack.display();

        // 8. size()
        System.out.println("\nOperation: size()");
        System.out.println("Current stack size: " + stack.size());

        // 9. isEmpty()
        System.out.println("\nOperation: isEmpty()");
        System.out.println("Is stack empty? " + stack.isEmpty());

        // 10. pop()
        System.out.println("\nOperation: pop()");
        System.out.println("Popped element: " + stack.pop());

        // 11. pop()
        System.out.println("\nOperation: pop()");
        System.out.println("Popped element: " + stack.pop());

        // 12. isEmpty()
        System.out.println("\nOperation: isEmpty()");
        System.out.println("Is stack empty? " + stack.isEmpty());

        // 13. pop() on an empty stack
        System.out.println("\nOperation: pop() on an empty stack");
        stack.pop();

        // Run all 4 additional challenges using the custom Stack
        StackChallenges.runAllChallenges();
    }
}
