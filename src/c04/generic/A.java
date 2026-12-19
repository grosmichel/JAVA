package c04.generic;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

// 타입타입(클래스타입)에만 쓸 수 있다고 선언
@Target(ElementType.TYPE)
public @interface A {
    String[] value();   // 속성은 추상메서드처럼 적는다.
}
