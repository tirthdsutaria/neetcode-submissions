class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = Arrays.stream(piles).max().getAsInt();
        if (piles.length == h) {
            return r;
        }
        int res = r;
        while (l <= r) {
            int mid = l+ (r-l) / 2;
            long time = 0;
            for (int p : piles) {
                time += Math.ceil((double) p / mid);
            }
            if (time <= h) {
                res = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return res;
    }
}
