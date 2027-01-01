class Solution {
    public boolean isAnagram(String s, String t) {
        List<Character> sArr = new ArrayList<>();
        List<Character> tArr = new ArrayList<>();

        for(int i = 0; i< s.length(); i++){
            sArr.add(s.charAt(i));
        }
        for(int i = 0; i< t.length(); i++){
            tArr.add(t.charAt(i));
        }

        if(s.length() != t.length()){
            return false;
        }

        for(Character c : sArr){
            if(!tArr.contains(c)){
                return false;
            }
            tArr.remove(c);
        }
        return true;
    }
}
