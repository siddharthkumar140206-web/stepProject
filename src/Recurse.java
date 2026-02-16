public class Recurse{

    // Recursive method
    static int recursiveAdd(int n) {
        if (n == 0) {        // Base case
            return 0;
        }
        return n + recursiveAdd(n - 1);  // Recursive case
    }

    public static void main(String[] args) {
        int number = 5;
        int result = recursiveAdd(number);
        System.out.println("Sum from 1 to " + number + " is: " + result);
    }
}
