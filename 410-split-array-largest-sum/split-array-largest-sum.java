class Solution {
    public int splitArray(int[] arr, int k) {
        int n=arr.length;
        if(k>n){
            return -1;
        }
       int low=0;
       int high=0;
       for(int i=0;i<n;i++){
        low=Math.max(low,arr[i]);
        high+=arr[i];
       }
       int ans=-1;
       while(low<=high){
        int mid=low+(high-low)/2;
       
       int student=1;
       int pages=0;
        
        for(int i=0;i<n;i++){
            if(pages+arr[i]<=mid){
                pages+=arr[i];
            }
            else{
                student++;
                pages=arr[i];
            }
        }
            if(student<=k){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        
       }
return ans;
    }
}