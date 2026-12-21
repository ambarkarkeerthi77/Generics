package generic;

public class Demo3 {
	public static <T> void printArr(T[] arr) {
		for( T value:arr) {
			System.out.println(value);
		}
	}
	public static void main(String[] args) {
		Integer[] number= {10,20,30};
		printArr(number);
		String[] name= {"a","b","c"};
		printArr(name);

	}
}