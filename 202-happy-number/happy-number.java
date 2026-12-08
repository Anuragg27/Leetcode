class Solution {
    public boolean isHappy(int n) {
        // create a hashset
        HashSet<Integer> set = new HashSet<>();
        while(n != 1){
            if(set.contains(n)){
                return false;
            }
            set.add(n);
            n = SquareSum(n);
        }
        return true;
    }
    // function to create digit square sum
    public static int SquareSum(int k){
        int temp = Math.abs(k);
        int sqSum = 0;

        while(temp > 0){
            int digit = temp % 10;
            sqSum += digit * digit;
            temp = temp/10;
        }
        return sqSum;
    }
}