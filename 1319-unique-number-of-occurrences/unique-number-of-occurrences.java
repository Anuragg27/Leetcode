class Solution {
     public boolean uniqueOccurrences(int[] arr) {
        // Create hashMap
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0) +1);
        }
        // Create hashSet to check for duplicate
        HashSet<Integer> set = new HashSet<>();
        for(int freq : map.values()){
            if(set.contains(freq)){
                return false;
            }
            set.add(freq);
        }
        return true;
    }
}