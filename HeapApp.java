import java.util.*;

public class HeapApp<E extends Comparable<E>> extends ArrayList<E>{

public HeapApp (){
   super();
}

public HeapApp(E [] data){
// must ensure that data has been a heap.
   for(int i = 0; i<data.length; i++)
       add(i, data[i]);
}


public String toString(){
   String s = "";
   return infixTravel(0, 1, s);
}

private String infixTravel(int localRoot, int depth, String s){
//for(int i = 1; i< depth; i++)
  s+="       ";
if (localRoot > size()-1)
   return s+="null\n";
else {
   String str ="";
   str = infixTravel(localRoot*2+1, depth+1, s);
   str+=s+""+get(localRoot)+"\n";
   str += infixTravel(localRoot*2+2, depth+1, s);
   return str;
}   
}

public void heap_item_remove(E item){
   if( contains(item)) {
      int index = indexOf(item);
      set(index, get(size()-1));
      remove(size()-1);
      heapfy(index);


      // locate the item’s position, replace it 
      // with the last element in the heap, and 
      // then restore the heap property by calling heapify().
   }
}


public void heapfy(int p){
   int left = 2 * p + 1;
   int right = 2 * p + 2;
   int smallest = p;
   if (left < size() && get(left).compareTo(get(smallest)) < 0) {
       smallest = left;
   }
   if (right < size() && get(right).compareTo(get(smallest)) < 0) {
       smallest = right;
   }
   if (smallest != p) {
       E temp = get(p);
       set(p, get(smallest));
       set(smallest, temp);
       heapfy(smallest);
   }  
// Assume the heap is a min-heap (parent must be ≤ children).
// Compare the current node (p) with its children (if they exist).
// If the heap property is violated, swap the parent with the appropriate child:
// For a min-heap: swap with the smaller child.
// Continue the process recursively on the swapped child 
// index until the heap property is restored or p becomes a leaf.
// Take advantage of the methods inherited from ArrayList.
}
 
public String sorted_out(){
   String s = "";
   while(size()>0){
      s+=get(0)+" ";
      heap_item_remove(get(0));
   }
   return s;

   
// repeatedly remove the root element (0), 
// append it to the result string, and 
// restore the heap property using
// heap_item_remove ()
}

public void heap_item_add(E item){
   add(item);
   surfacing(size()-1);
   
// To insert a new element into a heap, 
// place it at the end of the heap and 
// then repeatedly swap it with its parent 
// while moving upward until the heap 
// property is restored.   
}

public void surfacing(int p){
   if(p==0) return;
   int child = p;
   int parent = (p-1)/2;
   E lower = get(child);
   E upper = get(parent);
   if(lower.compareTo(upper)<0){
      set(parent, lower);
      set(child, upper);
      surfacing(parent);
   } 
}
}