class Solution {
    public boolean isAnagram(String s, String t) {
        long stringLength = s.length();
        System.out.println(stringLength);
        if (stringLength != t.length()) return false;
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();
        for(int i = 0 ; i < stringLength; i++){
            sMap.put(s.charAt(i), sMap.getOrDefault(s.charAt(i), 0) + 1);
            tMap.put(t.charAt(i), tMap.getOrDefault(t.charAt(i), 0) + 1);
        }

        if (sMap.equals(tMap)) return true;
        return false;
    }
}
