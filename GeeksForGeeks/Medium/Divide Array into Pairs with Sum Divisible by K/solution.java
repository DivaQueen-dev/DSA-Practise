class Solution {
    public boolean canPairs(int[] arr, int k) {
        // code here
        int n = arr.length;
               if(n % 2 == 1) return false;

               int [] mod = new int[k];

               for(int i : arr)
               {
                   mod[i % k]++;
               }

               if(mod[0]%2 == 1 ) return false;
               if(k%2 == 0 && mod[k/2] % 2 == 1) return false;

               int i = 1;
               int j = k - 1;

               while(j>=i)
               {
                   if(mod[j] != mod[i]) return false;

                   i++;
                   j--;
               }
               return true;
    }
}