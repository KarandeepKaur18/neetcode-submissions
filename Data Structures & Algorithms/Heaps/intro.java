import java.util.*;
class Main{
    public static void main(String args[]){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(30); pq.add(-2);pq.add(-39);
        System.out.println(pq.peek());
        System.out.println(pq.remove());
        System.out.println(pq.peek());
        System.out.println(pq);

        for(int el:pq){
          System.out.print(el+" ");
        }


    }
}