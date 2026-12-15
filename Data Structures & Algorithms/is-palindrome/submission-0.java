class Solution {
    public boolean isPalindrome(String s) {
        s=s.trim();
        String forw="";
        //s=s.toLowerCase();
        String rev="";
        int l=s.length();
        //=s.toCharArray();
        for(int i=0;i<l;i++){
            if(Character.isLetter(s.charAt(i)) || Character.isDigit(s.charAt(i))){
                forw+=s.charAt(i);
                rev=s.charAt(i)+rev;
            }
                
        }
        if(rev.equalsIgnoreCase(forw)){
            return true;
        }
        else
        return false;
    }
}
