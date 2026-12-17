class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        left[0]=1;
        for (int i=1; i<n; i++){
            if (i>=2 && nums[i]-nums[i-1] == nums[i-1]-nums[i-2]){
                left[i] = left[i-1]+1;
            }
            else{
                left[i] = 2;
            }
        }
        right[n-1]=1;
        for (int i=n-2; i>=0; i--){
            if (i+2<n && nums[i+1]-nums[i] == nums[i+2]-nums[i+1]){
                right[i] = right[i+1]+1;
            }
            else {
                right[i]=2;
            }
        }
        int answer=1;
        for (int i=0; i<n; i++){
            answer = Math.max(answer, left[i]);
            answer = Math.max(answer, right[i]);
        }
        answer = Math.max(answer, right[1]+1);
        answer = Math.max(answer, left[n-2]+1);
        for (int i=1; i<n-1; i++){
            int l = left[i-1];
            int r = right[i+1];
            answer = Math.max(answer, l+1);
            answer = Math.max(answer, r+1);
            long delta = (long)nums[i+1]-nums[i-1];
            long dl = (l>=2)?(long)nums[i-1]-nums[i-2]:0;
            long dr = (r>=2)?(long)nums[i+2]-nums[i+1]:0;
            if (l>=2 && delta == 2*dl){
                answer = Math.max(answer, l+2);
            }
            if (r>=2 && delta == 2*dr){
                answer = Math.max(answer, r+2);
            }
            if (l>=2 && r>=2 && dl==dr && delta==2*dl){
                answer = Math.max(answer, l+r+1);
            }
            if (l==1 && r==1 && delta%2==0){
                answer = Math.max(answer, 3);
            }
        }
        return answer;
    }
}