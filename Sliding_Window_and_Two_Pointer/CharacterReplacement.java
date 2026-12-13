package Sliding_Window_and_Two_Pointer;

/*
424. Longest Repeating Character Replacement
You are given a string s and an integer k. You can choose any character of the string and 
change it to any other uppercase English character. You can perform this operation at most k times.
Return the length of the longest substring containing the same letter you can get after performing the above operations.
*/

public class CharacterReplacement {
    public int characterReplacement(String s, int k) {
    int left=0;
    int maxFreq=0;
    int maxLength=0;
    int[] freq=new int[26];
      for(int right=0;right<s.length();right++){
        int index=s.charAt(right)-'A';
        freq[index]++;
        maxFreq=Math.max(maxFreq, freq[index]);
        while((right-left+1)-maxFreq>k){
          freq[s.charAt(left)-'A']--;
          left++;
        }
        maxLength=Math.max(maxLength, right-left+1);
      }
      return maxLength;
    }
}
