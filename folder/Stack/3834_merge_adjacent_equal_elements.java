class Solution {
    public List<Long> mergeAdjacent(int[] nums) {
        List<Long> l=new ArrayList<>();
        Stack<Long> s=new Stack<>();
        for(long n:nums){
            long curr=n;
            while(!s.isEmpty() && s.peek()==curr){
                s.pop();
                curr+=curr;
            }
            s.push(curr);
        }
        for(long e:s){
            l.add(e);
        }
        return l;
    }
}
