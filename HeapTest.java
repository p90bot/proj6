public class HeapTest{

public static void main(String args[]){ 
Integer [] data = {6, 18, 29, 20, 28, 39, 66, 37, 26, 76, 32, 74};
HeapApp a = new HeapApp(data);

System.out.println(a+"\n");
System.out.println("--------------");
a.heap_item_add(89);
System.out.println(a+"\n");
System.out.println("--------------");
a.heap_item_add(8);
System.out.println(a+"\n");
System.out.println("--------------");
System.out.println(a.sorted_out());

}
}