class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }

        Collections.sort(counts);

        int distinct = counts.size();
        int deletions = 0;

        for (int i = 0; distinct > k; i++) {
            deletions += counts.get(i);
            distinct--;
        }

        return deletions;
    }
}