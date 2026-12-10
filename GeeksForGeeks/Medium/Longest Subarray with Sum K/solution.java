class Solution {
    public int longestSubarray(int[] arr, int k) {
        // code here
        int prefixsum = 0;
        int length = 0;

        HashMap<Integer,Integer>  map = new HashMap<>();
        for(int i = 0 ;i<arr.length;i++){
            prefixsum += arr[i];

            if(prefixsum == k){
                length = Math.max(length,i+1);
            }

            if(map.containsKey(prefixsum-k)){
              int len = i - map.get(prefixsum-k);
              length = Math.max(len,length);
            }
            if(!map.containsKey(prefixsum)){
                map.put(prefixsum,i);
            }


        }
        return length;
    }
}