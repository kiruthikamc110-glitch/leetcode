// Last updated: 29/12/2026, 15:52:39
1class Solution {
2    public int addDigits(int num) {
3      if (num == 0) return 0;
4        return 1 + (num - 1) % 9;  
5    }
6}