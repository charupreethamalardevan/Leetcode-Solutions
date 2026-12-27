class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=0;
        for(int i=0;i<accounts.length;i++){
            int sum=0;
            for(int n:accounts[i]){
                sum+=n;
            }
            if(sum>max)max=sum;
        }
        return max;
    }
}
