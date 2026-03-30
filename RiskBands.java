public class RiskBands {
    public static void findFloorCeiling(int[] risks, int target) {
        int low = 0, high = risks.length - 1;
        int floor = -1, ceiling = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (risks[mid] == target) {
                floor = ceiling = risks[mid];
                break;
            } else if (risks[mid] < target) {
                floor = risks[mid];
                low = mid + 1;
            } else {
                ceiling = risks[mid];
                high = mid - 1;
            }
        }
        System.out.println("Binary floor: " + floor + ", ceiling: " + ceiling);
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};
        findFloorCeiling(risks, 30);
    }
}
