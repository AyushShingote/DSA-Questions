class Solution {
    public boolean isPalindrome(int x) {
        
        if(x < 0) {
            return false;
        }

        String str = String.valueOf(x);
int e = str.length() - 1;

        while(s < e) {
            if(str.charAt(s) != str.charAt(e)) {
                return false;
            }

            s++;
            e--;
        }

        return true;
    }
        int s = 0;
        
}