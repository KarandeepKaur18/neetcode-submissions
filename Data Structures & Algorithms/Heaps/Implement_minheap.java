
import java.util.ArrayList;

class Solution {

    ArrayList<Integer> heap = new ArrayList<>();

    public void initializeHeap() {
        heap.clear();
    }

    // Insert element
    public void insert(int key) {

        heap.add(key);

        int index = heap.size() - 1;

        // Heapify Up
        while (index > 0) {

            int parent = (index - 1) / 2;

            if (heap.get(parent) > heap.get(index)) {

                int temp = heap.get(parent);
                heap.set(parent, heap.get(index));
                heap.set(index, temp);

                index = parent;
            } 
            else {
                break;
            }
        }
    }

    // Change value at given index
    public void changeKey(int index, int newVal) {

        int oldVal = heap.get(index);

        heap.set(index, newVal);

        if (newVal < oldVal) {

            // Value decreased: Heapify Up
            while (index > 0) {

                int parent = (index - 1) / 2;

                if (heap.get(parent) > heap.get(index)) {

                    int temp = heap.get(parent);
                    heap.set(parent, heap.get(index));
                    heap.set(index, temp);

                    index = parent;
                } 
                else {
                    break;
                }
            }
        } 
        else {

            // Value increased: Heapify Down
            heapifyDown(index);
        }
    }

    // Extract minimum element
    public void extractMin() {

        if (heap.isEmpty()) {
            return;
        }

        int lastIndex = heap.size() - 1;

        // Replace root with last element
        heap.set(0, heap.get(lastIndex));

        // Remove last element
        heap.remove(lastIndex);

        // Restore Min Heap property
        if (!heap.isEmpty()) {
            heapifyDown(0);
        }
    }

    // Heapify Down
    private void heapifyDown(int index) {

        int n = heap.size();

        while (true) {

            int smallest = index;

            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < n && heap.get(left) < heap.get(smallest)) {
                smallest = left;
            }

            if (right < n && heap.get(right) < heap.get(smallest)) {
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            int temp = heap.get(index);
            heap.set(index, heap.get(smallest));
            heap.set(smallest, temp);

            index = smallest;
        }
    }

    // Check if heap is empty
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    // Get minimum element
    public int getMin() {
        return heap.get(0);
    }

    // Return heap size
    public int heapSize() {
        return heap.size();
    }
}
