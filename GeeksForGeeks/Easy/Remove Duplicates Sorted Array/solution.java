class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> sp = new ArrayList<>();

        for(int i =0;i<arr.length-1;i++){
            if(arr[i]!=arr[i+1]){
                sp.add(arr[i]);
            }
        }    
            sp.add(arr[arr.length-1]);

    return sp;
    }
}