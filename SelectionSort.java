import java.util.ArrayList;

public class SelectionSort{

public static <E extends Comparable <E>> void selection_sort(ArrayList<E> a)
{
int j = 0;
for (int p=0; p < a.size()-1; p++){
      int posMin = p;
      for(j = p+1; j<a.size(); j++){ 
         if(a.get(j).compareTo(a.get(posMin))<0) 
            posMin = j;
      }
      E temp = a.get(p);
      a.set(p, a.get(posMin));
      a.set(posMin, temp);
   }
}
}