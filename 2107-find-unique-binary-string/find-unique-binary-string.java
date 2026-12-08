class Solution {
    public String helper(int n, String curr, HashSet<String> set){
        if(curr.length() == n){
            if(!set.contains(curr)){
                return curr;
            }
            return "";
        }

        String ans = helper(n, curr + "0", set);
        if(!ans.equals("")){
            return ans;
        }

        return helper(n, curr + "1", set);
    }

    public String findDifferentBinaryString(String[] nums) {
        HashSet<String> set = new HashSet<>();

        int n = nums.length;

        for(String s : nums){
            set.add(s);
        }

        return helper(n, "", set);
    }
}