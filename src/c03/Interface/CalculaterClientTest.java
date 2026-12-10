package c03.Interface;

import java.util.Scanner;

class CalculatorClient {
    //Calculator calcLogic = new CalculatorStub();    // 구현 후엔 여기만 갈아끼우면 된다.
    Calculator calcLogic = new CalculatorImpl();

    public void add() {
        System.out.println("첫 번째 정수를 입력하시오.");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        System.out.println("두 번째 정수를 입력하시오.");
        int b = scanner.nextInt();
        System.out.printf("결과: %d+%d=%d%n", a, b, calcLogic.add(a, b));
    }
}

public class CalculaterClientTest {
    public static void main(String[] args) {
        CalculatorClient cc = new CalculatorClient();
        cc.add();
    }
}
