package Generics;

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
public class twogenerics {
public static void main(String[] args) {
	Box1<Integer,String> b1=new Box1<>();
	b1.setValue(100,"Patan");
	System.out.println(b1.getValue());
	System.out.println(b1.getname());
	Box1<String,Integer> b2=new Box1<>();
	b2.setValue("sathwika",20000);
	System.out.println(b2.getValue());
	System.out.println(b2.getname());
}
}
