public class stuUnit implements Comparable<stuUnit> {
      private String [] data = null; 
      private final int ID = 0;
      private final int A1 = 1;
      private final int Q1 = 2;
      private final int A2 = 3;
      private final int Q2 = 4;
      private final int A3 = 5;
      private final int EXAM = 6;
      private final int FINAL = 7;
      public stuUnit(String [] d){
         if (d!=null && d.length>=0) {
            data = new String [d.length];
            for(int i = 0; i<data.length; i++)
               data[i] = d[i];  
         }
         else
            data = null; 
         // end of if
      }// end of constructor
      public double get_element(int p){
         if(data!=null&&data.length>=0&&p>=0&&p<data.length)
            return Double.parseDouble(data[p]);
         else
            return 0;
      }
      public String toString(){
         return java.util.Arrays.toString(data);
      }
      public int compareTo(stuUnit r){
         double left = (data==null||data.length<8)?0:get_element(FINAL);
         double right = (r.data==null||r.data.length<8)?0:r.get_element(FINAL);
         if (left==right) return 0;
         else if (left<right) return 1;
         else  
            return -1;
      }

}
 