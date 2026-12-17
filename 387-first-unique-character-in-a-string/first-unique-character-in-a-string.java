class Solution {
    public int firstUniqChar(String s) {
        //Create LinkedHashMap
        LinkedHashMap<Character, Integer> LHM = new LinkedHashMap<>();
        for(int i = 0; i<s.length(); i++){
            LHM.put(s.charAt(i),LHM.getOrDefault(s.charAt(i), 0)+1);
        }
        // Get the characters with 1 frequency
        for(int i=0; i<s.length(); i++){
            if(LHM.get(s.charAt(i)) == 1){
                return i;
            }
        }
        return -1;
    }
}