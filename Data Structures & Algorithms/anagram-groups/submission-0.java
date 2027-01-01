class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }

        // Map: Key (Sorted String) -> Value (List of original strings)
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            // 1. Create the Key (Sort the string)
            char[] ca = s.toCharArray();
            Arrays.sort(ca);
            String key = String.valueOf(ca);

            // 2. Add to Map (Using modern Java 8+ 'computeIfAbsent')
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }
}