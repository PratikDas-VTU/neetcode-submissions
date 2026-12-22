class Solution {
    public int scoreOfString(String s) {
        int diff = 0;

        for(int i = 1;i<s.length();i++){
            diff += (int) Math.abs(((int) s.charAt(i)) - ((int) s.charAt(i-1)));
        }
        return diff;
    }
}