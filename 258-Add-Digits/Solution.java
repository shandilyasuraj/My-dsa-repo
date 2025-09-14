class Solution {
    // Digital Root formula
    // Time: O(1), Space: O(1)
    public int addDigits(int num) {
        if (num == 0) return 0;
        return 1 + (num - 1) % 9;
    }
}