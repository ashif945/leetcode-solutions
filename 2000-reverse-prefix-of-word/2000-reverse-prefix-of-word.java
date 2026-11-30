class Solution {
    public String reversePrefix(String word, char ch) {
        int n = word.length();
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++){
            char c = word.charAt(i);
            if(c != ch) continue;
            else {
                int j = i;
                while(j >= 0){
                    sb.append(word.charAt(j));
                    j--;
                }
                return sb.toString() + word.substring(i+1, n);
            }
        }
        return  word;
    }
}