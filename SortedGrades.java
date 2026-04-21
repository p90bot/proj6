import javax.swing.JOptionPane;
import java.util.*;
import java.io.*;

public class SortedGrades{
public static void main(String [] args){
   ArrayList<stuUnit> g = new ArrayList<>();
   String filename = 
      JOptionPane.showInputDialog("Enter the file name: ");
	File inputFile = new File (filename);
   
   try {   
   	Scanner input = new Scanner(inputFile);
      if(input.hasNext()) input.nextLine(); // reading out the titles.
      while(input.hasNext()){
      	String val = input.nextLine();
         String sep = "\\s+";
         String[] myArray = val.split(sep);
         g.add(new stuUnit(myArray));      
      }
      input.close();
   }
   catch (FileNotFoundException e)
   {
      System.out.println("file reading fails.");
   }
   System.out.print("original list of ID: [");
   for (stuUnit i : g) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
//   Your development starts from here and you can 
//   use any stuUnit and/or ArrayList method for the 
//   implementation, such as g.get().
//   You can also call any of the following sort methods:       
//   Collections.sort(g);  sort of ArrayList 
//   BubbleSort.bubble_sort(g);
//   InsertionSort.insertion_sort(g);
//   MergeSort.merge_sort(g);
//   QuickSort.quick_sort(g);
//   SelectionSort.selection_sort(g);
//   ShellSort.shell_sort(g);
}
}