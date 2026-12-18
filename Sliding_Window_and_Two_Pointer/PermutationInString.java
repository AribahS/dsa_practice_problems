package Sliding_Window_and_Two_Pointer;

import java.util.HashMap;

/*
567. Permutation in String
Given two strings s1 and s2, return true if s2 contains a permutation of s1, or false otherwise.
In other words, return true if one of s1's permutations is the substring of s2.
*/
public class PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
         if(s1.length() > s2.length()) {
            return false;
        }
        HashMap<Character, Integer> str1=new HashMap<>();
        HashMap<Character, Integer> str2=new HashMap<>();
        for(int i=0;i<s1.length();i++){
            str1.put(s1.charAt(i), str1.getOrDefault(s1.charAt(i),0)+1);
        }
        for(int i=0;i<s1.length();i++){
            str2.put(s2.charAt(i), str2.getOrDefault(s2.charAt(i),0)+1);
        }
        if(str1.equals(str2)){
            return true;
        }
        int left=0;
        for(int right=s1.length();right<s2.length();right++){
            char c=s2.charAt(right);
            str2.put(c, str2.getOrDefault(c,0)+1);

            char rem=s2.charAt(left);
            str2.put(rem, str2.get(rem)-1);

            if(str2.get(rem)==0){
                str2.remove(rem);
            }
            left++;
            if(str1.equals(str2)){
                return true;
            }
        }
        return false;
        
    }
}
