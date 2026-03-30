import java.util.Arrays;

public class AccountLookup {
    public static int binarySearch(String[] arr, String target) {
        int low = 0, high = arr.length - 1, comps = 0;
        while (low <= high) {
            comps++;
            int mid = low + (high - low) / 2;
            int res = target.compareTo(arr[mid]);
            if (res == 0) {
                System.out.println("Comparisons: " + comps);
                return mid;
            }
            if (res > 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] logs = {"accA", "accB", "accB", "accC"};
        Arrays.sort(logs); // Binary search requires sorted array
        int index = binarySearch(logs, "accB");
        System.out.println("Binary accB: index " + index);
    }
}