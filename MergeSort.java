import java.util.ArrayList;

public class MergeSort{
private static <E extends Comparable<E>> void merge(ArrayList<E> output, ArrayList<E> left, ArrayList<E> right){
   int il = 0;
   int ir = 0;
   int io = 0;
   while (il<left.size() && ir<right.size()){
      if(left.get(il).compareTo(right.get(ir))<0){
         output.set(io++, left.get(il++));
      }
      else
         output.set(io++, right.get(ir++));
   }
   while (il<left.size())
      output.set(io++, left.get(il++));
   while (ir<right.size())
      output.set(io++, right.get(ir++));
}

public static <E extends Comparable <E>> void merge_sort(ArrayList<E> a)
{
if (a.size()>1){
   int half = a.size()/2;
   ArrayList<E> left = new ArrayList<E>();
   ArrayList<E> right = new ArrayList<E>();
   for(int i = 0; i<half; i++)
      left.add(a.get(i));
   for(int i = half; i<a.size(); i++)
      right.add(a.get(i));
   merge_sort(left);
   merge_sort(right);
   merge(a, left, right);
   }
} // method
}//class