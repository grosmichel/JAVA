package c05.Collection;
import java.util.*;

public class Of {
    static void main(String[] args) {
        List<Integer> l = List.of(1,2,3); // 불변 리스트 생성
        //l.add(4); 추가 불가
        System.out.println(l);

        Set<Integer> s = Set.of(1,2,3); // 불변 리스트 생성
        //s.add(4); 추가 불가
        System.out.println(s);
    }
}
