class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] pref=new long[n];
        for(int i=n-2;i>=0;i--){
            pref[i]=pref[i+1]+nums[i+1];
        }
        // System.out.println(Arrays.toString(pref));
        long min=Long.MAX_VALUE;
        int mini=-1;
        long sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            long left=sum/(i+1);
            long right=i==n-1?0:pref[i]/(n-(i+1));
            long diff=Math.abs(left-right);
            if(min>diff){
                min=diff;
                mini=i;
            }
        }
        return mini;
    }
}