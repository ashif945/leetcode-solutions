class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int bucket = 0;
        char B;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == 'H'){
                if(i>0 && arr[i-1] == 'B'){
                    continue;
                }else if(i<arr.length-1 && arr[i+1] == '.'){
                    arr[i+1] = 'B';
                    bucket++;
                }else if(i>0 && arr[i-1] == '.'){
                    arr[i-1] = 'B';
                    bucket++;
                } else {
                    return -1;
                }
            }
        }
        return bucket;
    }
}