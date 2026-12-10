package c03.Interface;

public class CalculatorImpl implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;   // 로직 구현
    }
}
