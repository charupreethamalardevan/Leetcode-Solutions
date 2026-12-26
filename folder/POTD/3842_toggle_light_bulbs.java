class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res=new ArrayList<>();
        for(int n:bulbs){
            if(Collections.frequency(bulbs,n)%2!=0){
                res.add(n);
            }
        }
        Collections.sort(res);
        List<Integer> r=new ArrayList<>(new LinkedHashSet<>(res));
        return r;
    }
}
