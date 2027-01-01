    /* The isBadVersion API is defined in the parent class VersionControl.
        boolean isBadVersion(int version); */

    public class Solution extends VersionControl {
        public int firstBadVersion(int n) {
            return binarySearch(1,n);         
            
        }
        public int binarySearch(int left,int right){
            if(left==right)
            return left;
            int mid=left+(right-left)/2;
            
            boolean bad=isBadVersion(mid);
            if(bad){
                return binarySearch(left,mid);
            }
            else{
                return binarySearch(mid+1,right);
            }
            
        }
    }
