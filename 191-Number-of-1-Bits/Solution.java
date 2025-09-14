public class Solution {
    // Time O(1), Space O(1)
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n = n & (n - 1); // This clears the least significant bit
            count++;
        }
        return count;
    }
}