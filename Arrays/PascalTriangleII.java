package Arrays;
/*
119. Pascal's Triangle II
Given an integer rowIndex, return the rowIndexth (0-indexed) row of the Pascal's triangle.
*/
import java.util.ArrayList;
import java.util.List;

public class PascalTriangleII {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> list=new ArrayList<>();
        long val=1;
        list.add(1);
        for(int i=0;i<rowIndex;i++){
            val=val*(rowIndex-i)/(i+1);
            list.add((int)val);
        }
        return list;
    }
}
