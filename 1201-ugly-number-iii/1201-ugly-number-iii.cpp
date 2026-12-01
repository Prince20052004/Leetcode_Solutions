class Solution {
public:
    using ll=long long;
    const ll LIMIT=2000000000LL;
    ll ab, bc, ac, abc;
    ll countuglyno(ll n, ll a, ll b, ll c){
        return (n/a)+(n/b)+(n/c)-(n/ab)-(n/bc)-(n/ac)+(n/abc);
    }
    ll safe_lcm(ll x, ll y){
        if(x>LIMIT ||y>LIMIT)
            return LIMIT+1;
        ll g=gcd(x, y);
        if(x/g>(LIMIT)/y)
            return LIMIT+1;
        return (x/g)*y;
    }
    int nthUglyNumber(int n, int a, int b, int c) {
        ab=safe_lcm(1LL *a, 1LL *b);
        bc=safe_lcm(1LL *b, 1LL *c);
        ac=safe_lcm(1LL *a, 1LL *c);
        abc=safe_lcm(1LL *ab, 1LL *c);
        ll l=1;
        ll r=2e9;
        ll result=2e9;
        while(l<=r){
            ll mid=l+(r-l)/2;
            if(countuglyno(mid, a, b, c)>=n){
                result=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return result;
    }
};