import java.util.ArrayList;

public class BubbleSort{

public static <E extends Comparable <E>> void bubble_sort(ArrayList<E> a)
{
int j = 1;
boolean exchanges = false;

do{
   exchanges = false;
   for (int i=0; i < a.size()-j; i++){
      if(a.get(i).compareTo(a.get(i+1))>0){   
         E temp = a.get(i);
         a.set(i, a.get(i+1));
         a.set(i+1, temp);
         exchanges = true;
      } // end if
    }
    j++;
}
while(exchanges);
}
}