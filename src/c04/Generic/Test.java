package c04.Generic;

public class Test {
    static void genericTest(){
        Generic<String> strOnly = new Generic<>();

        strOnly.setSome("Hi");
        strOnly.showSome();
        strOnly.<Integer>onlyP(3);
    }

    static void main(String[] args) {

        genericTest();
        System.out.println();

        Grade s = Grade.SALES;
        Grade n = Grade.NORMAL;

        System.out.println(n.name());
        System.out.println(s.ordinal());
        System.out.println(n.ordinal());
    }
}
