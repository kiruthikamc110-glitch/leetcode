// Last updated: 28/12/2026, 14:25:40
1class Solution {
2    public boolean isPalindrome(String s) {
3        String clean = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
4        String reversed = new StringBuilder(clean).reverse().toString();
5        return clean.equals(reversed);
6    }
7}