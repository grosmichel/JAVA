package c05.Collection;
import java.util.*;

public class SetTest {

    static void main(String[] args) {
        Set<Integer> A = new HashSet<>();
        A.add(1);
        A.add(-1);
        System.out.println(A);

        Set<Integer> B = new HashSet<>();
        B.add(1);
        B.add(-1);
        System.out.println(B.equals(A));

        Set<String> C = new HashSet<>();
        String s1 = new String("1");
        String s2 = new String("1");
        C.add(s1);
        C.add(s2);
        System.out.println(s1.equals(s2));
        System.out.println(s1==s2);
        System.out.println(C);  // 주소가 달라도 값이 같으면 같은 원소 취급
    }
}
