class Solution {
    public boolean isPalindrome(int n) {
        
        String s = Integer.toString(n);
        int p = s.length()-1;
        int left = 0;
        int right = p;
        while(left<right){
            if(s.charAt(left) == s.charAt(right)){
            left++;
            right--;
            }
            else {
                return false;
            }
        }
        return true ;

    }
}