class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < arr.length; i++) {

            // Skip empty positions.
            if (arr[i] != 'H') {
                continue;
            }

            // Already fed by a bucket on the left.
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Prefer placing a bucket on the right.
            if (i + 1 < arr.length && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                buckets++;
            }

            // Otherwise, place a bucket on the left.
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                buckets++;
            }

            // No available position to feed this hamster.
            else {
                return -1;
            }
        }

        return buckets;
    }
}