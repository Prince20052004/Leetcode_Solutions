class Solution {
    final long LIMIT=2000000000L;
    long ab, bc, ac, abc;
    long countuglyno(long n, long a, long b, long c){
        return (n/a)+(n/b)+(n/c)-(n/ab)-(n/bc)-(n/ac)+(n/abc);
    }
    long safe_lcm(long x, long y){
        if(x>LIMIT ||y>LIMIT)
            return LIMIT+1;
        long g=gcd(x, y);
        if(x/g>(LIMIT)/y)
            return LIMIT+1;
        return (x/g)*y;
    }
    long gcd(long a, long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        ab=safe_lcm(1L *a, 1L *b);
        bc=safe_lcm(1L *b, 1L *c);
        ac=safe_lcm(1L *a, 1L *c);
        abc=safe_lcm(1L *ab, 1L *c);
        long l=1;
        long r=LIMIT;
        long result=LIMIT;
        while(l<=r){
            long mid=l+(r-l)/2;
            if(countuglyno(mid, a, b, c)>=n){
                result=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return (int)result;
    }
}