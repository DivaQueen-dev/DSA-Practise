class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        Queue<Integer> q = new LinkedList<>();
               List<Integer> ans = new ArrayList<>();
               for(int i=0;i<k-1;i++){
                   if(arr[i]<0){
                       q.add(i);
                   }
               }
               for(int i=k-1;i<arr.length;i++){
                   if(arr[i]<0){
                       q.add(i);
                   }
                   if(q.isEmpty()){
                       ans.add(0);
                   } else{
                       if(q.peek()<=i-k){
                           q.poll();
                       }
                       if(q.isEmpty()){
                           ans.add(0);
                       } else{
                           ans.add(arr[q.peek()]);
                       }
                   }
               }
               return ans;
    }
}