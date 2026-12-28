class Solution {
    public int mySqrt(int x) {
        long p = x;
        while(p*p>x){
            p=(p+x/p)/2;
        }
        return (int) p;
    }
}