class Solution {
     public boolean canConstruct(String ransomNote, String magazine) {
        if(ransomNote.length() > magazine.length()){
            return false;
        }
        // add magazine characters
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0; i<magazine.length(); i++) {
            map.put(magazine.charAt(i), map.getOrDefault(magazine.charAt(i), 0) + 1);
        }

        // now check
        for(int i = 0; i<ransomNote.length(); i++){
            if(map.containsKey(ransomNote.charAt(i))){
                if(map.get(ransomNote.charAt(i)) == 1){
                    map.remove(ransomNote.charAt(i));
                }else{
                    map.put(ransomNote.charAt(i),map.get(ransomNote.charAt(i)) -1);
                }
            }else{
                return false;
            }
        }
        return true;
    }
}