class Solution {
    public int longestConsecutive(int[] nums) {
        
Set<Integer> set = new HashSet<>();

for(int i : nums){

set.add(i);
}

int max=0;
for(int nj : set){
int c =0;
int l =0;
if(!set.contains(nj-1)){
c=nj;
l++;
while(set.contains(c+1)){
c++;
l++;
}

}

if(l>max)max=l;

}
return max;




    }
}
