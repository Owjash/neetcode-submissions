class Solution {
    public boolean isPalindrome(String s) {
       
      int left = 0;
      int right = s.length()-1;
      
      while(left < right){
        char l = s.charAt(left);
        char r = s.charAt(right);
        if(!isValid(l)){
            left++;
        }
        else if(!isValid(r)){
            right--;
        }
        else{
            if(Character.toLowerCase(l) != Character.toLowerCase(r)){
                return false;
                
            }
            left++;
            right--;
        }
      }
      return true;
    }
   public boolean isValid(char c){
    return ( c >= 'a' && c <='z' ) ||
           ( c >= '0' && c<= '9') ||
           ( c >= 'A' && c<='Z');
   }    
}
