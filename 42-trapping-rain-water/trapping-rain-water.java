class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[] stack= new int[n];

        int totalWater=0,top=-1;

        for(int i=0;i<n;i++){
            while(top>=0 && height[i]>height[stack[top]]){
                int valleyIdx = stack[top--];
                if (top == -1) {
                    break;
                }
            
                int leftWallIdx = stack[top]; 
                int rightWallIdx = i;         
            
                int width = rightWallIdx - leftWallIdx - 1;
                int boundedHeight = Math.min(height[leftWallIdx], height[rightWallIdx]) - height[valleyIdx];
            
                totalWater += width * boundedHeight;
            }

            stack[++top] = i;

        }

        return totalWater;
    }
}