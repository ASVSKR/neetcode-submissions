class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<List<Integer>, List<String>> map = new HashMap<>();
        List<List<String>> finalOutput = new ArrayList<>();

        for(String str : strs){
            List<Integer> list = Arrays.asList(new Integer[26]);
            for ( int i = 0 ; i < str.length() ; i++) {
                int idx = str.charAt(i) - 'a';
                Integer val = list.get(idx);
                if (val == null) list.set(idx, 0);
                list.set( idx , list.get(idx) + 1 );
            }
            map.computeIfAbsent(list, k -> new ArrayList<>()).add(str);
        }
        
        for (Map.Entry<List<Integer>, List<String>> entry : map.entrySet()){
            finalOutput.add(entry.getValue());
        }

        return finalOutput;
    }
}
