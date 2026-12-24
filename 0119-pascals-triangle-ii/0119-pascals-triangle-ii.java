
import java.util.*;

class Solution {
    public List<Integer> getRow(int rowIndex) {

        List<Integer> arr = new ArrayList<>();

        arr.add(1);

        for (int i = 1; i <= rowIndex; i++) {

            arr.add(0);

            for (int j = i; j > 0; j--) {
                arr.set(j, arr.get(j) + arr.get(j - 1));
            }
        }

        return arr;
    }
}
