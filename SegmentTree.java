public class SegmentTree {

    private int[] tree;
    private int n;

    public SegmentTree(int[] nums) {
        n = nums.length;
        tree = new int[4 * n];
        build(nums, 0, 0, n - 1);
    }

    private void build(int[] nums, int node, int start, int end) {
        if (start == end) {
            tree[node] = nums[start];
        } else {
            int mid = (start + end) / 2;
            build(nums, 2 * node + 1, start, mid);
            build(nums, 2 * node + 2, mid + 1, end);
            tree[node] = Math.max(tree[2 * node + 1],
                                  tree[2 * node + 2]);
        }
    }

    public void update(int idx, int val) {
        updateHelper(0, 0, n - 1, idx, val);
    }

    private void updateHelper(int node, int start, int end,
                              int idx, int val) {

        if (start == end) {
            tree[node] = val;
        } else {
            int mid = (start + end) / 2;
            if (idx <= mid)
                updateHelper(2 * node + 1, start, mid, idx, val);
            else
                updateHelper(2 * node + 2, mid + 1, end, idx, val);

            tree[node] = Math.max(tree[2 * node + 1],
                                  tree[2 * node + 2]);
        }
    }

    public int query(int l, int r) {
        return queryHelper(0, 0, n - 1, l, r);
    }

    private int queryHelper(int node, int start, int end,
                            int l, int r) {

        if (r < start || l > end)
            return Integer.MIN_VALUE;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return Math.max(
            queryHelper(2 * node + 1, start, mid, l, r),
            queryHelper(2 * node + 2, mid + 1, end, l, r)
        );
    }
}