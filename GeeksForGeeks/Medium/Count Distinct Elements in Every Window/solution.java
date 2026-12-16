class Solution {
    ArrayList<Integer> countDistinct(int arr[], int k) {
        // code here
        ArrayList<Integer>list=new ArrayList<>();
           Map<Integer,Integer>map=new HashMap<>();
           for(int i=0;i<k;i++){
               map.put(arr[i],map.getOrDefault(arr[i],0)+1);
           }
           list.add(map.size());
           for(int i=k;i<arr.length;i++){
               int key=arr[i-k];
               map.put(key,map.get(key)-1);
               if(map.get(key)==0){
                   map.remove(key);
               }
                   int newKey=arr[i];
                   map.put(newKey,map.getOrDefault(newKey,0)+1);

               list.add(map.size());
           }
           return list;
    }
}