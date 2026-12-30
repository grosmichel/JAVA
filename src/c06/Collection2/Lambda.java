package c06.Collection2;

public class Lambda {

    private static void useFunction1(MyFunctional1 function, String name) {
        function.printLine(); // default 메서드 호출
        function.sayHello(name);
    }

    private static void useFunction2(MyFunctional2 function, int num) {
        System.out.println("결과: " + function.numTo(num));
    }

    private static void useMultiAction(MultiAction action, String task) {
        action.start(task);
        action.end(task);
    }

    public static void main(String[] args) {
        MyFunctional1.guide(); // static 메서드 호출

        // --- [useFunction1] void 반환, 매개변수 1개 ---
        // 1) 매개변수 타입 + 중괄호 모두 명시
        useFunction1((String str) -> {
            System.out.println("1) 안녕하세요, " + str + "님!");
        }, "종현");

        // 2) 매개변수 타입 생략 (자동 추론)
        useFunction1((str) -> {
            System.out.println("2) 반갑습니다, " + str + "님!");
        }, "홍길동");

        // 3) 매개변수 1개 & 실행문 1줄 -> 소괄호, 중괄호, 세미콜론 생략
        useFunction1(str -> System.out.println("3) 화이팅, " + str + "!"), "SSAFY");


        // --- [useFunction2] double 반환, 매개변수 1개 ---
        // 4) 실행문이 여러 줄이면서 return이 필요한 경우 (중괄호, return 필수)
        useFunction2(num -> {
            System.out.println("입력값: " + num);
            return num * 1.1; // 부가세 10% 포함 금액
        }, 10000);

        // 5) return문만 1줄인 경우 (중괄호, return 생략)
        useFunction2(num -> num * 2.0, 7);


        // --- [MultiAction] 추상 메서드가 2개 이상인 경우 ---
        // 람다식 사용 불가 -> 여전히 익명 내부 클래스(Anonymous Inner Class) 사용
        useMultiAction(new MultiAction() {
            @Override
            public void start(String task) {
                System.out.println(task + " 시작");
            }

            @Override
            public void end(String task) {
                System.out.println(task + " 종료");
            }
        }, "알고리즘 복습");
    }
}
