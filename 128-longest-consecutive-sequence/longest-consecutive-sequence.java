class Solution {
   public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        //Create a hashset
        HashSet<Integer> set  = new HashSet<>();
        for(int i = 0; i<nums.length; i++){
            set.add(nums[i]);
        }
        int maxCon = 0;
        for(int num : set){
            if(!set.contains(num -1)){
                int curr = num;
                int currCon = 1;

                // count consecutive
                while(set.contains(curr + 1)){
                    curr++;
                    currCon++;
                }
                maxCon = Math.max(maxCon, currCon);
            }
        }
        return maxCon;
    }
}