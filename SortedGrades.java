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
   // 1. Collections.sort() - uses stuUnit's compareTo() (Final grade, descending)
   ArrayList<stuUnit> g1 = new ArrayList<>(g);
   Collections.sort(g1);
   System.out.print("\nCollections.sort() by Final (desc): [");
   for (stuUnit i : g1) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // 2. Bubble Sort
   ArrayList<stuUnit> g2 = new ArrayList<>(g);
   BubbleSort.bubble_sort(g2);
   System.out.print("Bubble sort by Final (desc): [");
   for (stuUnit i : g2) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // 3. Insertion Sort
   ArrayList<stuUnit> g3 = new ArrayList<>(g);
   InsertionSort.insertion_sort(g3);
   System.out.print("Insertion sort by Final (desc): [");
   for (stuUnit i : g3) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // 4. Merge Sort
   ArrayList<stuUnit> g4 = new ArrayList<>(g);
   MergeSort.merge_sort(g4);
   System.out.print("Merge sort by Final (desc): [");
   for (stuUnit i : g4) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // 5. Quick Sort
   ArrayList<stuUnit> g5 = new ArrayList<>(g);
   QuickSort.quick_sort(g5);
   System.out.print("Quick sort by Final (desc): [");
   for (stuUnit i : g5) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // 6. Selection Sort
   ArrayList<stuUnit> g6 = new ArrayList<>(g);
   SelectionSort.selection_sort(g6);
   System.out.print("Selection sort by Final (desc): [");
   for (stuUnit i : g6) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // 7. Shell Sort
   ArrayList<stuUnit> g7 = new ArrayList<>(g);
   ShellSort.shell_sort(g7);
   System.out.print("Shell sort by Final (desc): [");
   for (stuUnit i : g7) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // ============================================
   // BONUS: Sort by different criteria using Comparator
   // ============================================
   
   // Sort by ID (ascending) using Comparator
   ArrayList<stuUnit> gById = new ArrayList<>(g);
   Collections.sort(gById, new Comparator<stuUnit>() {
      public int compare(stuUnit s1, stuUnit s2) {
         return Double.compare(s1.get_element(0), s2.get_element(0));
      }
   });
   System.out.print("\nSorted by ID (asc): [");
   for (stuUnit i : gById) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // Sort by Exam score (descending) using Comparator
   ArrayList<stuUnit> gByExam = new ArrayList<>(g);
   Collections.sort(gByExam, new Comparator<stuUnit>() {
      public int compare(stuUnit s1, stuUnit s2) {
         return Double.compare(s2.get_element(6), s1.get_element(6)); // EXAM = 6
      }
   });
   System.out.print("Sorted by Exam (desc): [");
   for (stuUnit i : gByExam) {
      System.out.print((int)i.get_element(0)+",");
   }
   System.out.println("]");
   
   // Display top 5 students with full details
   System.out.println("\n--- Top 5 Students by Final Grade ---");
   for (int i = 0; i < Math.min(5, g1.size()); i++) {
      stuUnit s = g1.get(i);
      System.out.println("Rank " + (i+1) + ": ID=" + (int)s.get_element(0) 
         + ", Final=" + s.get_element(7) 
         + ", Exam=" + s.get_element(6));
   }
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