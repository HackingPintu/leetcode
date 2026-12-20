class Solution {
    public long subArrayRanges(int[] nums) {

        int[] nse=nse(nums);
        int[] pse=pse(nums);
        int[] nge=nge(nums);
        int[] pge=pge(nums);
        long smallTotal=0,largeTotal=0;

        for(int i=0;i<nums.length;i++){
            int smallLeft=i-pse[i];
            int smallRight=nse[i]-i;
            smallTotal+=(long)smallLeft*smallRight*nums[i];
            int largeLeft=i-pge[i];
            int largeRight=nge[i]-i;
            largeTotal+=(long)largeLeft*largeRight*nums[i];
        }

        return largeTotal-smallTotal;
        
    }

    public int[] nse(int[] nums){
        int n=nums.length,top=-1;
        int[] stack=new int[n],nse=new int[n];

        for(int i=n-1;i>=0;i--){

            while(top>=0 && nums[stack[top]]>nums[i]){
                top--;
            }

            nse[i]=top==-1?n:stack[top];

            top++;
            stack[top]=i;

        }

        return nse;
    }
    public int[] pse(int[] nums){
        int n=nums.length,top=-1;
        int[] stack=new int[n],pse=new int[n];

        for(int i=0;i<n;i++){

            while(top>=0 && nums[stack[top]]>=nums[i]){
                top--;
            }

            pse[i]=top==-1?-1:stack[top];

            top++;
            stack[top]=i;

        }

        return pse;
    }
    public int[] nge(int[] nums){
        int n=nums.length,top=-1;
        int[] stack=new int[n],nge=new int[n];

        for(int i=n-1;i>=0;i--){

            while(top>=0 && nums[stack[top]]<nums[i]){
                top--;
            }

            nge[i]=top==-1?n:stack[top];

            top++;
            stack[top]=i;

        }

        return nge;
    }
    public int[] pge(int[] nums){
        int n=nums.length,top=-1;
        int[] stack=new int[n],pge=new int[n];

        for(int i=0;i<n;i++){

            while(top>=0 && nums[stack[top]]<=nums[i]){
                top--;
            }

            pge[i]=top==-1?-1:stack[top];

            top++;
            stack[top]=i;

        }

        return pge;
    }
}