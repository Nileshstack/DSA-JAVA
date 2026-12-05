class Solution {
    public int solve(int []map, int n){
        if (n == 0) return map[0];
        int ans =0;
        int place=1;
        while(n>0){
            int rem = n%10;
            int rep=map[rem];
            ans+=rep*place;
            place*=10;
             n=n/10;
        }
        return ans;
    }
    public int[] sortJumbled(int[] mapping, int[] nums) {
        int n= nums.length;
        int [][] arr = new int[n][2];
        for(int i=0;i<n;i++){
            arr[i][0]=solve(mapping,nums[i]);
            arr[i][1]= nums[i];
        }
        Arrays.sort(arr,(a,b)-> Integer.compare(a[0],b[0]));
        int ans[]= new int[n];
        for(int i=0;i<n;i++){
          ans[i]= arr[i][1];
        }
        return ans;
    }
}