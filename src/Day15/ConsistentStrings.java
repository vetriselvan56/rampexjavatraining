package Day15;

class ConsistentStrings {
    public static int countConsistentStrings(String allowed, String[] words) {
        boolean[] set = new boolean[26];
        for (char c : allowed.toCharArray()) set[c - 'a'] = true;

        int count = 0;
        for (String w : words) {
            boolean ok = true;
            for (char c : w.toCharArray()) {
                if (!set[c - 'a']) { ok = false; break; }
            }
            if (ok) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        String allowed = "ab";
        String[] words = {"ad","bd","aaab","baa","badab"};
        System.out.println(countConsistentStrings(allowed, words)); // Output: 2
    }
}
