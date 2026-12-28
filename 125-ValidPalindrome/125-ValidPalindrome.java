// Last updated: 28/12/2026, 15:14:17
1class Solution {
2    public boolean isPalindrome(String s) {
3        int left = 0, right = s.length() - 1;
4
5        while (left < right) {
6            char l = s.charAt(left);
7            char r = s.charAt(right);
8
9            if (!Character.isLetterOrDigit(l)) {
10                left++;
11            } else if (!Character.isLetterOrDigit(r)) {
12                right--;
13            } else if (Character.toLowerCase(l) != Character.toLowerCase(r)) {
14                return false;
15            } else {
16                left++;
17                right--;
18            }
19        }
20        return true;
21    }
22}