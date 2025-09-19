public class Driver {
    public static void main(String[] args) {
        Calculator calc1 = new Calculator();
        calc1.add(5,3);
        calc1.display(); //Should show: Last result: 8, Operation: Addition

        Calculator calc2 = new Calculator();
        calc2.add(10,7);
        calc2.display(); //Should show: Last result: 17, Operation: Addition

        System.out.println(Calculator.multiply(4,6)); //Output: 24
    }
}
