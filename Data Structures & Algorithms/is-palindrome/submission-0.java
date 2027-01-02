class Solution {
    public boolean isPalindrome(String sl) {
        int i = 0;
        int j = sl.length() - 1;
        while(i < j) {
            while(i<j && !Character.isLetterOrDigit(sl.charAt(i))) {
                i++;
            }
            while(i<j && !Character.isLetterOrDigit(sl.charAt(j))) {
                j--;
            }
            if(Character.toLowerCase(sl.charAt(i)) != Character.toLowerCase(sl.charAt(j))) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
