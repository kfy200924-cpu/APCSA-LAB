public class Calculator {
    private int lastResult;
    private String operation;

    //Constructor
    public Calculator() {
        this.lastResult = 0;
        this.operation = "None";
    }
    public void add(int a, int b) {
        lastResult = a + b;
        operation = "Addition";
    }
    //Displays the last result and operation
    public void display() {
        System.out.println("Last result: " + lastResult);
        System.out.println("Operation: " + operation);
    }

    //Static method: doesn't depend on object state
    public static int multiply(int a, int b) {
        return a * b;
    }
}