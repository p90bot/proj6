import java.util.ArrayList;

public class ShellSort{

public static <E extends Comparable <E>> void shell_sort(ArrayList<E> a)
{
int j = 0;
for (int gap = a.size()/2; gap >0; gap /= 2){
   for(int i = gap; i<a.size(); i++){
      E tmp = a.get(i);
      for(j = i; j>=gap && 
         tmp.compareTo(a.get(j-gap))<0; j-= gap)
         a.set(j, a.get(j-gap));
      a.set(j, tmp);
   }
}
}
}