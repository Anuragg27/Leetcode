class Solution {
    public int[] topKFrequent(int[] nums, int k) {
         // Create a hashmap
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num,0) + 1);
        }

        // Create a priorityQueue
        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a,b) -> map.get(a) - map.get(b)
        );

        // maintain k elements
        for(int num : map.keySet()){
            pq.add(num);

            if(pq.size() > k){
                pq.poll();
            }
        }

        // store the ans in an array
        int[] ans = new int[k];

        for(int i = 0; i<k; i++){
            ans[i] = pq.poll();
        }
        return ans;
    }
}