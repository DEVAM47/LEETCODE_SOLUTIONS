class Solution { 
    public boolean count(int[] arr,int mid,int  m){
        int last=arr[0];
        int balls=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]-last>=mid){
                balls++;
                last=arr[i];
            }
        }
        if(m<=balls) return true;
        else return false;
    }
    public int maxDistance(int[] arr, int m) {
        Arrays.sort(arr);
        int n=arr.length;
        int max=arr[n-1]-arr[0];
        int i=0,j=max;
        int ans=-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            boolean x=count(arr,mid,m);

            if(x){
                i=mid+1;
                ans=mid;
            }
            else{
                j=mid-1;
            }
        }
        return ans;
    }
}