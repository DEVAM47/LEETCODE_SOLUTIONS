/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int i=0,j=n;
        int mid=0;
        while(i<=j){

             mid=i+(j-i)/2;
            boolean check=isBadVersion(mid);
            if(check==true){
               j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return i;
    }
}