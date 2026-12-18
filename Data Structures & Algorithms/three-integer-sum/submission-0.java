class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
List<List<Integer>> resultat = new ArrayList<>();
Arrays.sort(nums);
for(int i=0; i<nums.length-2; i++){
if(i>0 && nums[i]==nums[i-1] )continue;
int l =i+1 ; int r = nums.length -1; 

while(l<r){

if(nums[i]+nums[l]+nums[r]>0){
    r--;
}else if(nums[i]+nums[l]+nums[r]<0){
    l++;
}else{
resultat.add(Arrays.asList(nums[i],nums[l],nums[r]));
l++;
r--;
while(nums[l]==nums[l-1] && l<r)l++;


while(nums[r]==nums[r+1] && l<r)r--;



}









}

    }
 return resultat;   }


}







    

