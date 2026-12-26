class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        StringBuilder sb=new StringBuilder(s);
        int min=Integer.MAX_VALUE;
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
    
        }
        int c=0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]!=0){
                c++;
            }
        }
        if(c<=k){
            return 0;
        }
        Arrays.sort(freq);
        int d=0;
        for(int i=26-c;i<26-k;i++){
            d+=freq[i];
        }
        return d;

    }
}
