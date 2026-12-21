package generic;
class Box1<T,U>{
	private T value;
	private U name;
	public void setValue(T value,U name) {
		this.value=value;
		this.name=name;
	}
	public T getValue() {
		return value;
	}
	public U getname() {
		return name;
	}
}
public class Demo2 {
	public static void main(String[] args) {
		Box1<Integer,String> b1=new Box1<>();
		b1.setValue(100,"keerthi");
		System.out.println(b1.getValue());
		Box1<String,Integer> b2=new Box1<>();
		b2.setValue("keerthi",7000);
		System.out.println(b2.getValue());
	}
	
}
