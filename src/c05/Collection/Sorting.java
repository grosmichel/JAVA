package c05.Collection;
import java.util.*;

class Pair implements Comparable<Pair>{
    int x;
    int y;

    Pair(int x, int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public int compareTo(Pair o) {
        return Integer.compare(this.x,o.x); // 오르차순
        // return -Integer.compare(this.x,(o.x));
    }

    @Override
    public String toString() {
        return x+" "+y;
    }
}

public class Sorting {
    static void main(String[] args) {
        List<Pair> L = Arrays.asList(new Pair(1,2),new Pair(-1,1),new Pair(0,-2));

        // List 구현체가 내부적으로 toString()을 이미 오버라이드해 두었고, 그 안에서 각 요소의 toString()을 호출
        System.out.println(L.toString());

        Collections.sort(L);
        System.out.println(L.toString());
    }
}
