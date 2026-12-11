class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        int[] prefix = new int[n + 1];
        int[] suffix = new int[n + 1];
        Arrays.fill(prefix, m + 1);
        Arrays.fill(suffix, -1);

        prefix[0] = 0;
        for (int j = 0, k = 0; j < m && k < n; j++)
            if (t.charAt(j) == s.charAt(k)) prefix[++k] = j + 1;

        suffix[n] = m;
        for (int j = m - 1, k = n; j >= 0 && k > 0; j--)
            if (t.charAt(j) == s.charAt(k - 1)) suffix[--k] = j;

        for (int p = 0; p < n; p++)
            if (prefix[p] < suffix[p + 1]) return true;

        return false;
    }
}