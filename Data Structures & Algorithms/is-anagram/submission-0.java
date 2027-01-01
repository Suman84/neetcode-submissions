class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()){
            return false;
        }

        char[] s1 = s.toCharArray();
        char[] t1 = t.toCharArray();

        Map<Character,Integer> charCounts = new HashMap<>();


        for(char c : s1){
            Integer count = charCounts.getOrDefault(c,0) + 1;
            charCounts.put(c,count);
        }

        for(char c : t1){
            Integer count = charCounts.getOrDefault(c,0) - 1;
            charCounts.put(c,count);
        }

        for(Map.Entry<Character,Integer> entry : charCounts.entrySet()){
            if(entry.getValue() != 0){
                return false;
            }
        }
        return true;
    }
}
