class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            // List<Integer> list = Arrays.asList(new Integer[26]);
            char[] counts = new char[26];
            for ( int i = 0 ; i < str.length() ; i++) {
               counts[str.charAt(i) - 'a']++;
            }
            map.computeIfAbsent(new String(counts), k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
