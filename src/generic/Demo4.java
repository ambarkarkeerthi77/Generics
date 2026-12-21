package generic;
interface Data<T>{
	void display(T value);
}
class MyData<T> implements Data<T>{
	public void display(T value) {
		System.out.println(value);
	}
}

public class Demo4 {
	public static void main(String[] args) {
		MyData<Integer> d=new MyData<>();
		d.display(100);
		MyData<String> d1=new MyData<>();
		d1.display("keerthi");
	}
}