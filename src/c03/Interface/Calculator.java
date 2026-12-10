package c03.Interface;

public interface Calculator {
    int add(int a, int b);
}

class CalculatorStub implements Calculator {
    @Override
    public int add(int a, int b) {      // 임시구현
        System.out.printf("파라미터 확인: %d, %d\n", a, b);
        return 0;
    }
}