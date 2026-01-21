package dengandi.calculator;

//Calculator menerima operation dari luar
class Calculator {
    private Operation operation;

    public Calculator(Operation operation) {
        this.operation = operation;
    }

    public void calculate(int a, int b) {
        int result = operation.execute(a, b);
        System.out.println("Result: " + result);
    }
}