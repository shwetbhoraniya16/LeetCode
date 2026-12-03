class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        for(int n : nums1){
            s1.add(n);
        }
        for(int n : nums2){
            s2.add(n);
        }
        List<Integer> list1 = new ArrayList<>();
        for(int num : s1){
            if(!s2.contains(num)){
                list1.add(num);
            }
        }

        List<Integer> list2 = new ArrayList<>();
        for(int num : s2){
            if(!s1.contains(num)){
                list2.add(num);
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        ans.add(list1);
        ans.add(list2);

        return ans;
    }
}