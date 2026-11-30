
import java.util.Arrays;

public class Main {

    public static void heapifyDown(int[] nums, int n, int i) {

        int smallest = i;

        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && nums[left] < nums[smallest]) {
            smallest = left;
        }

        if (right < n && nums[right] < nums[smallest]) {
            smallest = right;
        }

        if (smallest != i) {

            int temp = nums[i];
            nums[i] = nums[smallest];
            nums[smallest] = temp;

            heapifyDown(nums, n, smallest);
        }
    }

    public static void buildMinHeap(int[] nums) {

        int n = nums.length;

        for (int i = (n / 2) - 1; i >= 0; i--) {
            heapifyDown(nums, n, i);
        }
    }
  
    public static void main(String[] args) {

        int[] nums = {6, 5, 2, 7, 1, 7};

        System.out.println("Original Array: " + Arrays.toString(nums));

        buildMinHeap(nums);

        System.out.println("Min Heap: " + Arrays.toString(nums));
    }
}
 