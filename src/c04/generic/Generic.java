package c04.generic;

public class Generic<T> {
    private T some;

    public void setSome(T some){
        this.some = some;
    }
    public void showSome(){
        System.out.println(some);
    }

    public <P> void onlyP(P p){
        System.out.println("It is P");
    }
}
