public class BubbleSort extends SortAlgorithm {

	public BubbleSort(int input_array[]) {
		super(input_array);
	}
	
    @Override
    public void sort() {
        boolean swapped;
        // Traverse through all array elements.
    	for (int i = 0; i < arr.length - 1; i++) {
            swapped = false;
            // Last i elements are already sorted, so we don't need to check them.
    		for (int j = 0; j < arr.length - i - 1; j++) {
    			comparison_counter += 1;
                // Swap if the element found is greater than the next element.    
    			if (arr[j] > arr[j + 1]) {
    				swap(j, j + 1);
                    swapped = true;
    			}
    		}
            // If no two elements were swapped in the inner loop, then the array is already sorted.
            if (!swapped) {
                break;
            }
    	}
    }
    
    @Override
    public void print() {
    	System.out.print("Bubble Sort\t=>\t");
    	super.print();
    }
}
