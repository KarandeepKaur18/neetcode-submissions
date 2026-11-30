class Solution {

    ArrayList<Integer> heap = new ArrayList<>();
    public void initializeHeap() {
        heap.clear();
    }

    public void insert(int key) {
        heap.add(key);

        int index = heap.size()-1;

        while(index > 0){
            int parent = (index-1)/2;
            if(heap.get(parent) < heap.get(index)){
                int temp = heap.get(parent);
                heap.set(parent,heap.get(index));
                heap.set(index,temp);

                index = parent;
            }else{
                break;
            }
        }
    }

    public void changeKey(int index, int newVal) {
        int oldval = heap.get(index);
        heap.set(index,newVal);

        if(oldVal < newVal){
            while(index > 0){
                int parent = (index-1)/2;

                if(heap.get(parent) < heap.get(index)){
                    int temp = heap.get(parent);
                    heap.set(parent,heap.get(index));
                    heap.set(index,temp);

                    index = parent;
                }else{
                    break;
                }
            }
        }else{
            heapifydown(index);
        }
    }


     private void heapifyDown(int index) {
        int n = heap.size();

        while (true) {
            int largest = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < n && heap.get(left) > heap.get(largest)) {
                largest = left;
            }

            // >= ensures LEFT child is selected if both children are equal
            if (right < n && heap.get(right) > heap.get(largest)) {
                largest = right;
            }

            if (largest == index) {
                break;
            }

            int temp = heap.get(index);
            heap.set(index, heap.get(largest));
            heap.set(largest, temp);

            index = largest;
        }
    }

    public void extractMax() {
        if (heap.isEmpty()) return;

        int lastIndex = heap.size() - 1;

        heap.set(0, heap.get(lastIndex));
        heap.remove(lastIndex);

        if (!heap.isEmpty()) {
            heapifyDown(0);
        }
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int getMax() {
       return heap.get(0);
    }

    public int heapSize() {
        return heap.size();
    }
}