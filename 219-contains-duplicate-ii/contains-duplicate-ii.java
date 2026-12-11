class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // Create a Hashmap
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            // check if the key already exists
            if(map.containsKey(nums[i])){
                // if yes -> Check fo abs Diff
                if(Math.abs(i - map.get(nums[i])) <= k){
                    return true;
                }else{
                    // update i
                    map.put(nums[i], i);
                }
            }else{
                map.put(nums[i], i);
            }
        }
        return false;
    }
}