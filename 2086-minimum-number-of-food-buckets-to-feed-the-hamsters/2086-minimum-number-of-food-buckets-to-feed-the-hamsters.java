
class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 'H') {
                continue;
            }

            // Already fed from the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Place bucket on the right
            if (i + 1 < arr.length && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            }

            // Otherwise, place bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                count++;
            }

            // Impossible to feed
            else {
                return -1;
            }
        }

        return count;
    }
}
