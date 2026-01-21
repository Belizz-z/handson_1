package dengandi.calculator;

public class Main {
    public static void main(String[] args) {
        new Calculator(new Addition()).calculate(5, 3);       // Result: 8
        new Calculator(new Multiplication()).calculate(5, 3); // Result: 15
        new Calculator(new Subtraction()).calculate(5, 3);    // Result: 2
    }
}