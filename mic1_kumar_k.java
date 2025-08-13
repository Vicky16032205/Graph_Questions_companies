import java.util.*;

public class mic1_kumar_k {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        makeGraph(list);           // graph formation done here.
        int[] indegree = new int[7];

        writeIndegree(list, indegree); // here we will be constructing the array having all nodes indegree stored for calculation.

        Queue<Integer> queue = new LinkedList<>();
        boolean[] rem = new boolean[7];

        for(int i=0;i<7;i++){
            if(indegree[i] <= 1){
                rem[i] = true;
                queue.add(i);
            }
        }

        if(queue.isEmpty()){
            System.out.println("Time required to remove all nodes having either 0 or 1 is: "+0);
            return;
        }
        
        int count = 0;
        System.out.println(calculateTime(count, indegree, list, queue, rem));
    }

    public static int calculateTime(int count, int[] indegree, ArrayList<ArrayList<Integer>> list, Queue<Integer> queue, boolean[] rem){
        while(!queue.isEmpty()){
            count++;
            int size = queue.size();

            for(int i=0;i<size;i++){
                int node = queue.poll();

                for(int j : list.get(node)){
                    if(!rem[j]){
                        indegree[j]--;
                        if(indegree[j] <= 1 && !rem[j]){
                            queue.add(j);
                            rem[j] = true;
                        }
                    }
                }
            }
        }
        return count;
    }

    public static void writeIndegree(ArrayList<ArrayList<Integer>> list, int[] indegree){
        for(int i=0;i<7;i++){
            indegree[i] = list.get(i).size();
        }
    }

    public static void makeGraph(ArrayList<ArrayList<Integer>> list){
        for(int i=0;i<7;i++){
            list.add(new ArrayList<>());
        }

        list.get(0).add(1);
        list.get(0).add(2);

        list.get(1).add(0);
        list.get(1).add(2);
        list.get(1).add(4);

        list.get(2).add(0);
        list.get(2).add(1);

        list.get(4).add(1);
        list.get(4).add(5);
        list.get(4).add(6);

        list.get(5).add(4);
        
        list.get(6).add(4);
        /*
        0 --- 1 --- 4 --- 5
        \     /     |
          \  /      |               this is how our graph will look like;
            2       6

        basically the question is saying that we need to calculate total time that
        will be required to remove all the nodes from the graph such that no node will
        have 0 or 1 indegree.
        at 1 second, you have to remove all nodes having 1 or 0 indegree and then move to the next second
        atlast return the time taken to do so.
        */
    }
}