class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n];
        for(int i=0; i<n; i++){
            if(lights[i]>0){
                int l=Math.max(0, i-lights[i]);
                int r=Math.min(n-1, i+lights[i]);
                diff[l]+=1;
                if(r+1<n){
                    diff[r+1]-=1;
                }
            }
        }
        int cumsum=0;
        int result=0;
        for(int i=0; i<n; i++){
            cumsum+=diff[i];
            if(cumsum==0){
                result+=1;
                cumsum+=1;
                int r=Math.min(n-1, i+2);
                if(r+1<n){
                    diff[r+1]-=1;
                }
            }
        }
        return result;
    }
}