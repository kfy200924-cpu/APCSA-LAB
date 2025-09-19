public class MathUtils {
    public static void main(String[] args) {
        System.out.println("The average is: " + average(2,3));
        System.out.println("The slope for this function is: " + slope(3,2,6,5));
        System.out.println("The difference is: " + difference(5,2));
        System.out.println("The square is: " + square(3));
        System.out.println("The distance between these two points is: " + distance(6,5,6,6));
        System.out.println(add(5,3));
        System.out.println(add(5.5,3.2));
    }
    //Given two integers x and y, returns their average.
    public static double average(int x, int y) {
        return (x + y) / 2.0;
    }

    //Given two points (x1, y1) and (x2, y2), returns the slope of the line through them.
    public static double slope(int x1, int y1, int x2, int y2) {
        return (double) (y2 - y1) / (x2 - x1);
    }

    //Given two integers x and y, returns the difference x - y.
    public static int difference(int x, int y) {
        return (x - y);
    }

    //Given an integer x, returns x * x.
    public static int square(int x) {
        return (x * x);
    }

    //Given two points on the plane, returns the distance between them.
    public static double distance(int x1, int y1, int x2, int y2) {
        return (Math.sqrt(square((x2 - x1)) + square((y2 - y1))));
    }
    //Add two integers
    public static int add(int x, int y) {
        return x + y;
    }

    //Add two doubles
    public static double add(double x, double y) {
        return x + y;
    }
}
/*
REFLECTION:
1. Why are methods useful in programming?
Ans: Methods are useful in programming because they allow code reuse and modularity.
2. What is the difference between a static and non-static method? Give an example.
Ans: A static method belongs to the class, while a non-static method belongs to an instance of the class. Example: static void method() {} vs. void method() {}.
3. When should you use 'void' as a return type?
Ans: Use void as a return type when a method doesn't need to return any value.
4. How does method overloading work? Why is it helpful?
Ans: Method overloading allows multiple methods with the same name but different parameters, helping with readability and flexibility.
5. Why was it important to use your own methods in the 'distance' function?
Ans: Using methods in the distance function ensures consistency and also for better code organization.
 */
