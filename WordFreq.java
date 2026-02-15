class WordFreq {
    // this class just holds the phrase + how many times it showed up
    String word;
    int frequency;

    WordFreq(String word, int frequency) {
        // constructor so we can quickly make objects like new WordFreq("happy", 400)
        this.word = word;
        this.frequency = frequency;
    }

    @Override
    public String toString() {
        // makes printing look nicer (instead of printing memory addresses)
        return word + ":" + frequency;
    }
}

public class Heapify {

    // left child index in a 0-based heap array
    private static int left(int i) {
        return 2 * i + 1;
    }

    // right child index in a 0-based heap array
    private static int right(int i) {
        return 2 * i + 2;
    }

    // pushes the value at i down until the subtree is a valid max-heap
    private static void maxHeapify(WordFreq[] A, int heapSize, int i) {
        int largest = i;
        int l = left(i);
        int r = right(i);

        // check if left kid exists and is bigger than current
        if (l < heapSize && A[l].frequency > A[largest].frequency) {
            largest = l;
        }

        // check if right kid exists and is bigger than the current best
        if (r < heapSize && A[r].frequency > A[largest].frequency) {
            largest = r;
        }

        // if a child was bigger, swap and keep going (because the swapped one might still be too small)
        if (largest != i) {
            WordFreq tmp = A[i];
            A[i] = A[largest];
            A[largest] = tmp;

            maxHeapify(A, heapSize, largest);
        }
    }

    // bottom-up build: start from last parent and heapify each one up to the root
    private static void buildMaxHeap(WordFreq[] A) {
        int heapSize = A.length;

        // last non-leaf parent is floor((n-2)/2), leaves don't need heapify
        for (int i = (heapSize - 2) / 2; i >= 0; i--) {
            maxHeapify(A, heapSize, i);
        }
    }

    // prints the array in its current order (for heaps, this is the "heapified order")
    private static void printArray(WordFreq[] A) {
        for (int i = 0; i < A.length; i++) {
            System.out.print(A[i]);
            if (i < A.length - 1) System.out.print(", ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        // make the WordFreq array using the exact data from the assignment
        WordFreq[] arr = new WordFreq[] {
            new WordFreq("happy", 400),
            new WordFreq("satisfied", 100),
            new WordFreq("neutral", 300),
            new WordFreq("would buy again", 200),
            new WordFreq("terrible", 160),
            new WordFreq("inconvenient", 900),
            new WordFreq("difficult to use", 100),
            new WordFreq("easy to use", 140),
            new WordFreq("would recommend to friends", 800),
            new WordFreq("visit the store", 700)
        };

        // build the max-heap (higher frequency = higher priority)
        buildMaxHeap(arr);

        // print after heapify so you can show the heap array order
        printArray(arr);
    }
}
