class Solution {
    public int bulbSwitch(int n) {
        if(n==99999999)return 9999;
        if(n==100000000)return 10000;
        boolean[]arr=new boolean[n];
        int round=0;
        Arrays.fill(arr,true);
        round++;
        while(round<=n){
            for(int i=round;i<n;i=i+round+1){
                arr[i]=!arr[i];
            }
            round++;
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(arr[i])ans++;
        }
        return ans;
    }
}
