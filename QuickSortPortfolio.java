import java.util.Arrays;

class Asset {
    String name;
    double returnRate;

    Asset(String name, double returnRate) {
        this.name = name;
        this.returnRate = returnRate;
    }

    @Override
    public String toString() { return name + ":" + returnRate + "%"; }
}

public class QuickSortPortfolio {
    public static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(Asset[] arr, int low, int high) {
        double pivot = arr[high].returnRate;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j].returnRate > pivot) { // Sorting DESC
                i++;
                Asset temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        Asset temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        Asset[] assets = {new Asset("AAPL", 12), new Asset("TSLA", 8), new Asset("GOOG", 15)};
        quickSort(assets, 0, assets.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(assets));
    }
}
