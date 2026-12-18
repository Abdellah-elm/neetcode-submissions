class Solution {
    public int trap(int[] height) {
        int maxl[]= new int[height.length];
        int maxr []=new int [height.length];
int s =0;
int m =0; int q =0;
for(int i = 0 ; i<height.length ; i++){
q=Math.max(q,height[i]);
maxl[i]=q;

}

for(int i = height.length-1 ; i>=0 ; i--){
m=Math.max(m,height[i]);
maxr[i]=m;

}
for(int i = 0 ; i<height.length ; i++){

s +=Math.min(maxl[i],maxr[i])-height[i];


}

return s;





    }
}
