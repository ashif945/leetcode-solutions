class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int[] letter = new int[26];
        Arrays.fill(letter, -1);
        for(int i=0; i<s.length(); i++){
            letter[s.charAt(i) - 'a'] = i;
            for(int j=0; j<26; j++){
                ans += letter[j] + 1;
            }
        }
        return ans;
    }
}