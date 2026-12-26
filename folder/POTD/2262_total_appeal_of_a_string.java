class Solution {
    public long appealSum(String s) {
        int[] p=new int[26];
        Arrays.fill(p,-1);
        long sum=0;
        int n=s.length();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int prev=p[ch-'a'];
            p[ch-'a']=i;
            sum+=(long)(i-prev)*(n-i);


        }
        return sum;
    }
}
