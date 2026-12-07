class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[1], b[1]));
        // int cnt=0;

        // for(int i=0;i<pairs.length){
        //     int prev=0;
        //     for(int j=0;j<pairs[0].length){
                
        //     }
        // }

        int prev = 0;
        int n = pairs.length;
        int count = 1;
        // sort(pairs.begin(),pairs.end(),comparator);

        for(int current = 1;current<pairs.length;current++){
            if(pairs[prev][1] < pairs[current][0]){
                prev = current;
                count++;
            }
        }
        return count;

        // ArrayList<Integer> nums = new ArrayList<>();

        // int[] nums = new int[pairs.length*2];

        // int index=0;
        // for(int[] arr :pairs){
        //     for(int i=0;i<arr.length;i++){
        //         nums[index++]=arr[i];
        //     }
        // }

        // System.out.println(Arrays.toString(nums));

        // return 0;
    }
}