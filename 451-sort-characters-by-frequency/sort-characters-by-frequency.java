class Solution {

    public String frequencySort(String s) {
        // Create a hashmap
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i<s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0) + 1);
        }
        // Create a list and store the characters
        List<Character> list = new ArrayList<>(map.keySet());
        list.sort((a,b) -> map.get(b) - map.get(a));

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<list.size(); i++){
            char ch = list.get(i);

            for(int j = 0; j<map.get(ch); j++){
                sb.append(ch);
            }
        }
        // change sb to string
        return sb.toString();
    }
}