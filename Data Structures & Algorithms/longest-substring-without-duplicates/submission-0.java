class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;int l =0; 
Set<Character> set = new HashSet<>();
for(int i= 0 ; i<s.length();i++){
char x = s.charAt(i);
while(set.contains(x)){
set.remove(s.charAt(l));
    l++;
}


set.add(x);
max=Math.max(max,i-l+1);


}


return max;








    }
}
