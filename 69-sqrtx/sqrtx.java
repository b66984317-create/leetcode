class Solution {
    public int mySqrt(int x) {
        if(x<=1){
            return x;
        }
        int p = x/2+1;
        while(p>x/p){
            p=(p+x/p)/2;
        }
        return  p;
    }
}