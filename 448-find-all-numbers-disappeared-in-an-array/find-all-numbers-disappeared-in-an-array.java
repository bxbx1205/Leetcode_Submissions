class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int num:nums){
            hs.add(num);
        }
        int n = nums.length;
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=1;i<=n;i++){
            if(!hs.contains(i)) list.add(i);    
        }

        return list;
    }
}