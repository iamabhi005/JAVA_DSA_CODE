class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> Set1 = new HashSet<>();
        for(int num : nums1){
         Set1.add(num);
        }
        // Set<Integer> resultSet = new HashSet<>();
        // for (int num : nums2){
        //   Set1.add(num);
        // }
        Set<Integer> resultSet = new HashSet<>();
        for(int num : nums2){
            if(Set1.contains(num)){
                resultSet.add(num);
            }
        }
int[] result = new int[resultSet.size()];
int i = 0;
for(int num : resultSet){
    result[i] = num;
    i++;
}
return result;
    }
}