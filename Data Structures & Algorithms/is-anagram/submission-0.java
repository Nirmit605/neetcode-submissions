class Solution {
    public boolean isAnagram(String s, String t) {
        //s1 = s.toLowerCase();
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        String sorted1 = new String(chars);

        //t1 = t.toLowerCase();
        char[] chars2 = t.toCharArray();
        Arrays.sort(chars2);
        String sorted2 = new String(chars2);
        if(sorted1.equalsIgnoreCase(sorted2)){
            return true;
        }
        return false;
    }
}
