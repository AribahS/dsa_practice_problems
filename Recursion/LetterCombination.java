package Recursion;

import java.util.ArrayList;
import java.util.List;
/*
17. Letter Combinations of a Phone Number
Given a string containing digits from 2-9 inclusive, 
return all possible letter combinations that the number could represent. Return the answer in any order.
A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.
*/
public class LetterCombination {
    private void backtrack(int index, String digits, String[] mapping, StringBuilder current, List<String> answer){
        if(index==digits.length()){
            answer.add(current.toString());
            return;
        }
       String letters=mapping[digits.charAt(index) - '0'];
        for(int i=0;i<letters.length();i++){
            current.append(letters.charAt(i));
            backtrack(index+1, digits, mapping, current, answer);
            current.deleteCharAt(current.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> answer= new ArrayList<>();
         if (digits.length() == 0) {
            return answer;
        }
        String[] mapping={
            "", "", "abc","def","ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        backtrack(0, digits, mapping, new StringBuilder(), answer);

        return answer;
    }
}
