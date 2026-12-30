package c06.Collection2;
import java.lang.FunctionalInterface;


// 1. 함수형 인터페이스: 추상 메서드가 정확히 1개 (default, static, Object 메서드는 개수에서 제외)[cite: 2]
@FunctionalInterface
interface MyFunctional1 {
    void sayHello(String name); // 유일한 추상 메서드

    // default / static 메서드가 있어도 @FunctionalInterface 유지 가능
    default void printLine() {
        System.out.println("--------------------");
    }

    static void guide() {
        System.out.println("[안내] 인사말을 출력하는 함수형 인터페이스입니다.");
    }
}

@FunctionalInterface
interface MyFunctional2 {
    double numTo(int num); // 유일한 추상 메서드

    // Comparator<T>의 equals(Object obj)처럼 Object 클래스의 메서드는 추상 메서드 개수에 포함되지 않음
    boolean equals(Object obj);
}

// 2. 일반 인터페이스: 추상 메서드가 2개 이상 -> @FunctionalInterface 붙이면 컴파일 오류 발생[cite: 2]
interface MultiAction {
    void start(String task);
    void end(String task);
}
