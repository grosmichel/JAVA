package c02.Polymorphism;

class SuperClass {
    String x = "super";

    public void method() {
        System.out.println("super class method");
    }

    @Override
    public String toString() {      // 와! 너 정말 **핵심**을 찔렀어!
        return "x : "+this.x;
    }
}

class SubClass extends SuperClass {
    public SubClass() {
        this.x = "sub"; // 새 변수를 만들지 않고 부모의 x 값을 덮어씀
    }

    @Override
    public void method() {
        System.out.println("sub class method");
    }
}

public class MemberBindingTest {

    public static void main(String[] args) {
        SubClass subClass = new SubClass();
        System.out.println(subClass.x);
        subClass.method();

        SuperClass superClass = subClass;
        System.out.println(superClass.x);
        superClass.method();    // 인스턴스메서드라서 동적바인딩된다.


        System.out.println(new SuperClass());      // 내 맘대로 출력되죠?
        System.out.println(new SubClass());
    }
}
