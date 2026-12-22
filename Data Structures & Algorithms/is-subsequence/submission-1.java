class Solution {
    public boolean isSubsequence(String s, String t) {
        boolean [] arr = new boolean[s.length()];
        int j = 0;
        for(int i = 0;i < t.length();i++){
            if(j < s.length() && t.charAt(i) == s.charAt(j)){
                arr[j] = true;
                j++;
            }
        }
        for(int i = 0;i<s.length();i++){
            if(arr[i] == false) return false;
        }
        return true;
    }
}