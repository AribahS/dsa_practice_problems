package Recursion;
import java.util.ArrayList;
/*
Generate Binary Strings Without Consecutive 1s
Given an integer n, return all binary strings of length n that do not contain consecutive 1s. 
Return the result in lexicographically increasing order.
A binary string is a string consisting only of characters '0' and '1'.
*/
public class GenerateBinaryStrings {
    public ArrayList<String> generateBinaryStrings(int n) {
        ArrayList<String> result = new ArrayList<>();
        generate(n, "", result);
        return result;
    }
    public void generate(int n, String current, ArrayList<String> result){
        if(current.length()==n){
            result.add(current);
            return;
        }
        generate(n, current+"0", result);
        if(current.length()==0 || current.charAt(current.length()-1)!='1'){
            generate(n, current+"1", result);
        }
    }
}
