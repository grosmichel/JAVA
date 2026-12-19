package generic;

public class Test {
    static void genericTest(){
        Generic<String> strOnly = new Generic<>();

        strOnly.setSome("Hi");
        strOnly.showSome();
        strOnly.<Integer>onlyP(3);
    }

    static void main() {

        genericTest();
    }
}
