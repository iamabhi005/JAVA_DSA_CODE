class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] freq = new int[1001];
        for(int num : nums1){
            freq[num]++;
        }
        List<Integer> matched = new ArrayList<>();
        for(int num : nums2){
            if(freq[num]>0){
                matched.add(num);
                freq[num]--;
            }
        }
int[] result = new int[matched.size()];
for (int i=0; i<matched.size();i++){
    result[i] = matched.get(i);
}
return result;
        
    }
}