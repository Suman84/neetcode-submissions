public class Solution {

    /*
     * Encodes a list of strings to a single string.
     * Strategy: Prefix every word with its length and a delimiter.
     * Example: ["Hello", "World"] -> "5#Hello5#World"
     */
    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length());
            sb.append("#");
            sb.append(str);
        }
        return sb.toString();
    }

    /*
     * Decodes a single string to a list of strings.
     * Strategy: Read the length up to the delimiter, then extract the specific substring.
     */
    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        
        while (i < str.length()) {
            // 1. Find the delimiter starting from our current index 'i'
            int delimiterIndex = str.indexOf("#", i);
            
            // 2. The length is the number string between 'i' and the delimiter
            int length = Integer.parseInt(str.substring(i, delimiterIndex));
            
            // 3. Extract the actual word using the length
            // Content starts after delimiter (#) and ends at start + length
            int contentStart = delimiterIndex + 1;
            int contentEnd = contentStart + length;
            
            String word = str.substring(contentStart, contentEnd);
            res.add(word);
            
            // 4. Move our pointer 'i' to the beginning of the NEXT segment
            i = contentEnd;
        }
        
        return res;
    }
}