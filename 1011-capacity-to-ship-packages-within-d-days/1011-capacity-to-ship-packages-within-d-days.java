class Solution {
    public boolean count(int[] arr,int days,int mid){
        int sum=0,c=1;
        for(int i=0;i<arr.length;i++ ){
            if(sum+arr[i]<=mid){
                sum+=arr[i];
            }
            else{
                c++;
                sum=arr[i];

            }
            

        }
        if(c<=days) return true;
            else return false;
    }
    public int shipWithinDays(int[] arr, int days) {
        int max=0,sum=0;
        for(int i=0;i<arr.length;i++){
            max=Math.max(arr[i],max);
            sum+=arr[i];
        }
        int i=max;
        int j=sum;
        while(i<=j){
            int mid=i+(j-i)/2;

        boolean flag=count(arr,days,mid );
        if(flag){
            j=mid-1;
            
        }
        else{
            i=mid+1;
        }
        }
        return i;
    }
}