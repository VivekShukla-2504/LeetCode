class Solution {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> parent = new HashMap<>();
        int ops = 0;
        for(int l = 0, r = nums.length-1;l<r;l++,r--)
        {
            int rootL = find(parent, nums[l]);
            int rootR = find(parent, nums[r]);

            if(rootL != rootR)
            {
                parent.put(rootL, rootR);
                ops++;
            }
        }
        return ops;
    }
    private int find(Map<Integer, Integer> parent,int x)
    {
        Integer p = parent.get(x);
        if(p == null) return x;
        int root = find(parent , p);
        parent.put(x,root);
        return root;
    }
}