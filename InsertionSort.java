import java.util.ArrayList;

public class InsertionSort{

public static <E extends Comparable <E>> void insertion_sort(ArrayList<E> a)
{
int j = 0;
for (int p =1; p < a.size(); p++){
      E tmp = a.get(p);
      for(j = p; j>0 && 
         tmp.compareTo(a.get(j-1))<0; j--)
         a.set(j, a.get(j-1));
      a.set(j, tmp);
   }
}
}