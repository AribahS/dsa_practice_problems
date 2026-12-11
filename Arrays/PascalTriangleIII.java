package Arrays;
/*
Pascal's Triangle III
Given an integer n, return the first n (1-Indexed) rows of Pascal's triangle.
*/

import java.util.ArrayList;
import java.util.List;

public class PascalTriangleIII {
    public List<List<Integer>> pascalTriangleIII(int n) {

        List<List<Integer>> ans = new ArrayList<>();

        for (int j = 0; j < n; j++) {

            List<Integer> list = new ArrayList<>();

            long val = 1;
            list.add(1);

            for (int i = 0; i < j; i++) {

                val = val * (j - i) / (i + 1);

                list.add((int) val);
            }

            ans.add(list);
        }

        return ans;
    }
}
