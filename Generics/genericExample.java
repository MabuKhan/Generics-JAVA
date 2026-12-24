package Generics;
import java.util.ArrayList;
public class genericExample {
public static void main(String[] args) {
	ArrayList<Integer> List=new ArrayList<>();
	List.add(190);
	List.add(555);
	List.add(25);
	Integer num=List.get(1);
	System.out.println(num);
}
}
