import java.util.ArrayList;

public class QuickSort{

public static <E extends Comparable <E>> void quick_sort(ArrayList<E> a)
{
   quicksort(a, 0, a.size()-1);
}
private static <E extends Comparable <E>> void quicksort(ArrayList<E> a, int first, int last){
if(first < last){
   int i = partition(a, first, last);
   quicksort(a, first, i-1);
   quicksort(a, i+1, last);
   }
}// method

private static <E extends Comparable <E>> void swap(ArrayList<E> a, int left, int right){
   E temp = a.get(left);
   a.set(left, a.get(right));
   a.set(right, temp);
} 

private static <E extends Comparable <E>> void bubblesort3units(ArrayList<E> a, int first, int last){
   int middle = (first+last)/2;
   if(a.get(middle).compareTo(a.get(first))<0)
      swap(a, first, middle);
   if(a.get(last).compareTo(a.get(middle))<0)
      swap(a, middle, last);
   if(a.get(middle).compareTo(a.get(first))<0)
      swap(a, first, middle);
}
  
private static <E extends Comparable <E>> int partition(ArrayList<E> a, int first, int last){
bubblesort3units(a, first, last);
swap(a, first, (first+last)/2);
E p = a.get(first);
int up = first;
int down = last;
do{
   while( (up<last)&&(p.compareTo(a.get(up))>=0)) up++;
   while(p.compareTo(a.get(down))<0) down--;
   if(up<down){
      swap(a, up, down);
   }
} while(up<down);
swap(a, first, down);
return down;   
}
}
