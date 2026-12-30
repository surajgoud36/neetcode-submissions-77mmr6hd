class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer,List<Integer>> adj = new HashMap<>();
        for(int i=0;i<numCourses;i++){
            adj.put(i,new ArrayList<>());
        }
        int[] ind = new int[numCourses];
        for(int[] x: prerequisites){
            adj.get(x[1]).add(x[0]);
            ind[x[0]]++;
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for(int i=0;i<numCourses;i++){
            if(ind[i] == 0)
                queue.add(i);
        }

        int completed = 0;
        while(!queue.isEmpty()){
            int guy = queue.pollFirst();
            for(int child : adj.get(guy)){
                ind[child]--;
                if(ind[child] == 0)
                    queue.add(child);
            }
            completed++;
        }
        return completed == numCourses;
    }
}
