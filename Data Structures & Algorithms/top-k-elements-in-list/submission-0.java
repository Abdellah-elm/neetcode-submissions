class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        

HashMap<Integer ,Integer> map = new HashMap<>();
HashMap<Integer ,List<Integer> >map2 = new HashMap<>();

for(int i=0; i<nums.length ;i++){
if(map.containsKey(nums[i])){
    map.put(nums[i],map.get(nums[i])+1);
}else{
map.put(nums[i],1);
}
}

for( int n : map.keySet()){

int freq = map.get(n);

if(!map2.containsKey(freq)){
    map2.put(freq , new ArrayList<>());
}
map2.get(freq).add(n);
}
int[] tab = new int[k];
int y =0;
for(int i = nums.length ;i>=0;i--){

if(map2.containsKey(i)){
 for(int o : map2.get(i)){
    tab[y++]=o;
 if(y==k) return tab;
 }

}

}



return tab;









    }
}
