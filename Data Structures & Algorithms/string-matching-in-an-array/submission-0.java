class Solution {
    public List<String> stringMatching(String[] words) {
       ArrayList<String> list = new ArrayList<>();
        for(int i = 0;i<words.length;i++){
            if(isMatch(words,i,words[i])){
                list.add(words[i]);
            }
        }
        return list;
    }
    static boolean isMatch(String[] words, int index, String s){
        for(int i = 0;i<words.length;i++){
            if( i != index && words[i].contains(s)){
                return true;
            }
        }
        return false;
    }
}