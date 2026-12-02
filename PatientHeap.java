// PatientHeap.java
// Our own heap (priority queue) for patients.
// Severity 1 is the most critical, so the patient with the SMALLEST
// severity number should be at the top. That makes this a MIN heap.
// If two patients have the same severity, the one with the smaller ID
// (who came first) is treated first.

import java.util.ArrayList;

public class PatientHeap {
    private ArrayList<Patient> heap = new ArrayList<>();

    // returns true if patient a should be treated before patient b
    private boolean hasHigherPriority(Patient a, Patient b) {
        if (a.getSeverity() != b.getSeverity()) {
            return a.getSeverity() < b.getSeverity();
        }
        return a.getId() < b.getId();   // same severity -> first come first served
    }

    private void swap(int i, int j) {
        Patient temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    // add a new patient at the end, then move it up to the right place
    public void insert(Patient p) {
        heap.add(p);
        heapifyUp(heap.size() - 1);
    }

    // look at the most urgent patient without removing
    public Patient peek() {
        if (heap.isEmpty()) {
            return null;
        }
        return heap.get(0);
    }

    // remove and return the most urgent patient
    public Patient extractMin() {
        if (heap.isEmpty()) {
            return null;
        }
        Patient top = heap.get(0);
        Patient last = heap.remove(heap.size() - 1);   // take the last patient out
        if (!heap.isEmpty()) {
            heap.set(0, last);   // put it at the root
            heapifyDown(0);      // move it down to the right place
        }
        return top;
    }

    // move the patient at index i up till heap is correct
    private void heapifyUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (hasHigherPriority(heap.get(i), heap.get(parent))) {
                swap(i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }

    // move the patient at index i down till heap is correct
    private void heapifyDown(int i) {
        int n = heap.size();
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int best = i;

            if (left < n && hasHigherPriority(heap.get(left), heap.get(best))) {
                best = left;
            }
            if (right < n && hasHigherPriority(heap.get(right), heap.get(best))) {
                best = right;
            }

            if (best == i) {
                break;   // already in the right place
            }
            swap(i, best);
            i = best;
        }
    }

    // change the severity of a waiting patient and fix the heap
    public boolean updateSeverity(int id, int newSeverity) {
        for (int i = 0; i < heap.size(); i++) {
            if (heap.get(i).getId() == id) {
                int oldSeverity = heap.get(i).getSeverity();
                heap.get(i).setSeverity(newSeverity);

                if (newSeverity < oldSeverity) {
                    heapifyUp(i);     // became more urgent
                } else {
                    heapifyDown(i);   // became less urgent
                }
                return true;
            }
        }
        return false;   // patient not found
    }

    // show all waiting patients in priority order
    // (we copy the heap first so the real heap is not changed)
    public void display() {
        if (heap.isEmpty()) {
            System.out.println("No patients waiting.");
            return;
        }

        PatientHeap copy = new PatientHeap();
        copy.heap = new ArrayList<>(this.heap);

        Patient.printHeader();
        while (!copy.isEmpty()) {
            copy.extractMin().printRow();
        }
    }
}
