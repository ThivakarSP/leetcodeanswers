class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();

        for(String s : strs){
            int[] count = new int[26];

            for(char ch : s.toCharArray()){
                count[ch - 'a']++;
            }

            StringBuilder sb = new StringBuilder();

            for(int i : count){
                sb.append("#").append(i);
            }

            String key = sb.toString();

            map.computeIfAbsent(key,k-> new ArrayList<>()).add(s); 
        }

        return new ArrayList(map.values());
    }
}