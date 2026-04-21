public class ArrayFullSingleLinkedList<E extends Comparable<E>> {
private Node<E> head = null;

public void add(E item){
   head = new Node<E>(item, head);
}
   
public String toString(){
   Node<E> nodeRef = head;
   StringBuilder result = new StringBuilder();
   while (nodeRef!=null){
      result.append(nodeRef.data);
      if(nodeRef.next!=null)
         result.append(" ==> ");
      nodeRef = nodeRef.next;
   }
   return result.toString();
}

public void addLast(E item){
   if (head==null) head = new Node<E>(item, null);
   else{
      Node<E> nodeRef = head;
      while (nodeRef.next != null){
         nodeRef = nodeRef.next;
      }
      nodeRef.next = new Node<E>(item, null);
   }
}

public E remove(){
   Node<E> nodeRef = head;
   if (nodeRef != null){
      head = head.next;
      return nodeRef.data;
   }
   else{
      return null;
   }
}

public E element(int i) {
   Node<E> nodeRef = head;
   int c = 0;
   while (nodeRef!=null && c<i)
   {
      nodeRef=nodeRef.next;
      c++;
   }
   if(nodeRef!=null)
   return nodeRef.data;
   else return null;
}

// test materials
// 2) add(index, object)
public void add(int index, E item){
   if (index == 0){
      head = new Node<E>(item, head); 
      return;
   }
   Node<E> nodeRef = head;
   int c = 1;
   if (head == null) return;
   while (nodeRef.next!=null && c < index)
   {
      nodeRef=nodeRef.next;
      c++;
   }
   if (nodeRef == null) {
      return; 
   }
   if (c==index)
      nodeRef.next = new Node<E>(item, nodeRef.next); 
}

// 3) remove (object)
public void remove (E item){
   Node<E> nodeRef = head;
   if (head == null) return;
   if (item.compareTo(head.data)==0) head = head.next;
   while (nodeRef.next!=null)
      {
         if(item.compareTo(nodeRef.next.data)==0) 
            nodeRef.next = nodeRef.next.next;
      }
}

// 4) remove(index)
public E remove(int index){
   E ret;
   if (index == 0){
      if(head!=null) {
         ret = head.data;
         head = head.next;
         return ret;
      }
      else return null;
   }
   else{
      Node<E> nodeRef = head;
      int c = 0;
      while (nodeRef!=null && c < index-1)
      {
         nodeRef=nodeRef.next;
         c++;
      }
      if(nodeRef!=null && nodeRef.next!=null) {
         ret = nodeRef.next.data;
         nodeRef.next = nodeRef.next.next;
         return ret;
      } 
      else 
         return null;
   }
}

// 5) set(index, object)
public void set (int index, E item){
   Node<E> nodeRef = head;
   int c = 0;
   while (nodeRef!=null && c < index)
   {
      nodeRef=nodeRef.next;
      c++;
   }
   if(nodeRef!=null) nodeRef.data = item;
}

// 6) int indexOf(object)
public int indexOf (E item){
   Node<E> nodeRef = head;
   int c = 0;
   int ret=-1;
   while (nodeRef!=null && ret<0)
   {
      if(item.compareTo(nodeRef.data)==0) 
         ret = c;
      nodeRef=nodeRef.next;
      c++;
   }
   return ret;
}


// 7) object get(index)
public E get(int index){
return element(index);
}

// 8) int size
public int size(){
   Node<E> nodeRef = head;
   int c = 0;
   while (nodeRef!=null)
   {
      nodeRef=nodeRef.next;
      c++;
   }
   return c;
}

// 9) boolean contains(object)
public boolean contains(E item){
   Node<E> nodeRef = head;
   boolean flag = false;
   while (nodeRef!=null && flag==false)
   {  
      if(item.compareTo(nodeRef.data)==0)
         flag = true;
      nodeRef=nodeRef.next;
   }
   return flag;   
}

// 10) clear
public void clear(){
   head = null;
}

private static class Node<E> {
private E data;
private Node<E> next;

private Node(E item){
   data = item;
   next = null;
   }

private Node(E item, Node<E> nodeRef){
   data = item;
   next = nodeRef;
}
}
}   