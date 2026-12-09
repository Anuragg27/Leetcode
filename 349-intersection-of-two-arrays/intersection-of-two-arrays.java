class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
          HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();

        for(int i =0; i<nums1.length; i++){
            set.add(nums1[i]);
        }
        int j = 0;
        for(int i =0; i<nums2.length; i++){
            if(set.contains(nums2[i])){
                list.add(nums2[i]);
                j++;
                set.remove(nums2[i]);
            }
        }
        //convert arraylist to array
        int res[] = new int[list.size()];
        for(int i = 0; i<list.size(); i++){
            res[i] = list.get(i);
        }
        return res;

    }
}