public class NodeUnit implements Comparable<NodeUnit> {
      private String data = null; 
      private int count = 0;
      private NodeUnit left;
      private NodeUnit right;
      public  NodeUnit(String item){
         data = item;
         count = 1;
      }
      public NodeUnit(String item, NodeUnit refLeft, NodeUnit refRight){
         data = item;
         left = refLeft;
         right = refRight;
      }
      public void update(){
         if(data!=null&&count>=0)
            count++;
         return;
      }
      public String toString(){
         return "["+data+", "+count+"]";
      }
      public String getInfo(){
         return data;
      }
      public int getCount(){
            return count;
      }
      public int compareTo(NodeUnit r){
//         return data.compareTo(r.data);
         if(count<r.count) return 1;
         else if (count == r.count) return 0;
         else return -1;
      }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NodeUnit)) return false;
        NodeUnit that = (NodeUnit) o;
        return (this.data.equals(that.data));
//        return (this.count == that.count);
    }

}
 