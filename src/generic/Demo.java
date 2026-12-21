package generic;
class Box<T> {
    private T value;
    public void setValue(T value) {
        this.value = value;
    }
    public T getValue() {
        return value;
    }
}
public class Demo {
    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>();
        b1.setValue(700);
        System.out.println(b1.getValue());
        Box<String> b2 = new Box<>();
        b2.setValue("Pandu");
        System.out.println(b2.getValue());
    }
}