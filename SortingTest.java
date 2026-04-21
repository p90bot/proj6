import java.util.ArrayList;
import java.util.Collections;



public class SortingTest{

public static void main(String args[]){
ArrayList<String> names = new ArrayList<String>();
names.add("Ajeet");
names.add("Harry");
names.add("Chaitanya");
names.add("Steve");
names.add("Anuj");
Collections.sort(names);
System.out.println("Colloection sorting: \t\t"+names);
Collections.sort(names, Collections.reverseOrder()); 
System.out.println("Collection reversed: \t\t"+names);

String [] a = {"Ajeet", "Harry", "Chaitanya", "Steve", "Anuj"};

names = new ArrayList<String>();
for(int i = 0; i<a.length; i++){
   names.add(a[i]);
}
SelectionSort.selection_sort(names);
System.out.println("selection sorting: \t\t"+names);

names = new ArrayList<String>();
for(int i = 0; i<a.length; i++){
   names.add(a[i]);
}
BubbleSort.bubble_sort(names);
System.out.println("bubble sorting: \t\t"+names);

names = new ArrayList<String>();
for(int i = 0; i<a.length; i++){
   names.add(a[i]);
}
InsertionSort.insertion_sort(names);
System.out.println("insertion sorting: \t\t"+names);

names = new ArrayList<String>();
for(int i = 0; i<a.length; i++){
   names.add(a[i]);
}
ShellSort.shell_sort(names);
System.out.println("shell sorting: \t\t\t"+names);

HeapApp h = new HeapApp();
for(int i = 0; i<a.length; i++){
   h.heap_item_add(a[i]);
}
System.out.println("heap sorting: \t\t\t"+h.sorted_out());

names = new ArrayList<String>();
for(int i = 0; i<a.length; i++){
   names.add(a[i]);
}
MergeSort.merge_sort(names);
System.out.println("merge sorting: \t\t\t"+names);

names = new ArrayList<String>();
for(int i = 0; i<a.length; i++){
   names.add(a[i]);
}
QuickSort.quick_sort(names);
System.out.println("quick sorting: \t\t\t"+names);
}
}