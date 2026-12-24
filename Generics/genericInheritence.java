package Generics;

import Generics.Data;
import Generics.MyData;

interface Data<T>{
	void display(T value);
}
class MyData<T> implements Data<T>{
	public void display(T value) {
		System.out.println(value);
	}
}
public class genericInheritence {
public static void main(String[] args) {
	MyData<Integer> ob=new MyData<>();
	ob.display(100);
	MyData<String> ob1=new MyData<>();
	ob1.display("Patan");
}
}
