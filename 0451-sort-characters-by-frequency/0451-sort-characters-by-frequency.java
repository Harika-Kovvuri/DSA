class Solution {
    public String frequencySort(String s) {
        StringBuilder ans = new StringBuilder();
        Map<Character, Integer> hmap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            hmap.put(ch, hmap.getOrDefault(ch, 0) + 1);
        }

        List<Character> temp = new ArrayList<>(hmap.keySet());
        Collections.sort(temp, (a, b) -> {
            if (hmap.get(a) != hmap.get(b)) {
                return hmap.get(b) - hmap.get(a);
            }
            return a - b;
        });

        for (char ch : temp) {
            int freq = hmap.get(ch);
            while (freq > 0) {
                ans.append(ch);
                freq--;
            }
        }
        return ans.toString();
    }
}