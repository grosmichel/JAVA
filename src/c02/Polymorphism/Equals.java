package c02.Polymorphism;

import java.util.Arrays;

public class Equals {
    static void main() {
        String x1 = new String("xyz");
        String x2 = new String("xyz");

        System.out.println(x1 == x2);   // false
        System.out.println(x1.equals(x2));  // true

        // 문자배열로도 비교해보자. 이때는 .equals가 아니라 따로 정의된 Arrays.equals를 사용한다.
        System.out.println(x1.toCharArray() == x2.toCharArray());   // false
        System.out.println(Arrays.equals(x1.toCharArray(), x2.toCharArray()));  // true

        Integer a1 = 128;
        Integer a2 = 128;
        System.out.println(a1+" "+a2);
        System.out.println(a1==a2);     // Integer는 127 넘어가면 == 안먹힌다.

    }
}
