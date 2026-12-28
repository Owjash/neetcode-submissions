class Solution {
    public int lengthOfLongestSubstring(String s) {
        int a =0;
        int maxlength = 0;
         
         HashSet < Character> set = new HashSet<>();
        for(int i =0; i<s.length(); i++){
          
         while(set.contains(s.charAt(i))){
            set.remove(s.charAt(a));
            a++;
         }
          set.add(s.charAt(i));
          maxlength = Math.max(maxlength, i-a+1);
        }
       return maxlength;



    }
}
