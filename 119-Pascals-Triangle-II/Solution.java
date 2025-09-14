import java.util.ArrayList;
import java.util.List;

class Solution {
    // Time: O(k), Space: O(k) where k is rowIndex
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>(rowIndex + 1);
        long val = 1;
        for (int j = 0; j <= rowIndex; j++) {
            row.add((int) val);
            val = val * (rowIndex - j) / (j + 1);
        }
        return row;
    }
}