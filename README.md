# Divide & Conquer Algorithms — Assignment 1

## 📌 Architecture Notes
- **MergeSort**
    - Recursion depth is controlled by splitting into equal halves (O(log n)).
    - Extra memory is minimized by using a *single reusable buffer* (`int[] buf`).
    - For small subarrays, it switches to *Insertion Sort* (~16).

- **QuickSort**
    - Uses a *randomized pivot* to avoid worst cases.
    - The *recursion on smaller partition* strategy keeps stack depth ~ O(log n).
    - Works in-place, no new arrays are created.

- **Deterministic Select (Median-of-Medians)**
    - Split into groups of 5 → sort each group with insertion sort.
    - Pivot chosen via “median of medians”.
    - Partition done in-place.
    - Recursion only in the smaller needed side → limited depth.

- **Closest Pair of Points**
    - Sort points by X once (O(n log n)).
    - Temporary *strip* array per recursion (≤ O(n)).
    - At most 7–8 neighbors checked in the strip → linear per level.

---

## 📊 Recurrence Analysis

- **MergeSort**  
  T(n) = 2T(n/2) + O(n) → **Θ(n log n)**.

- **QuickSort (average case)**  
  T(n) = T(n/2) + T(n/2) + O(n).  
  Work per level = O(n), depth ≈ O(log n).  
  ⇒ **O(n log n)** average, stack depth O(log n).  
  Worst case = O(n²).

- **Deterministic Select**  
  T(n) = T(n/5) + T(7n/10) + O(n).  
  ⇒ **O(n)** (linear).  
  Depth = O(log n).

- **Closest Pair of Points**  
  T(n) = 2T(n/2) + O(n) → **Θ(n log n)**.

---

## 📈 Plots

Measured for n ∈ {1000, 2000, 5000, 10000, 20000, 50000, 100000}.

- **Time vs n**
    - MergeSort & Closest Pair → ~ n log n growth.
    - QuickSort faster than MergeSort (better cache).
    - Deterministic Select → almost linear but slower constants.

- **Depth vs n**
    - MergeSort: ~ log₂n.
    - QuickSort: O(log n) with smaller partition recursion.
    - Select: small depth, linear work each step.
    - Closest Pair: ~ log₂n depth.

## 📊 Experimental Results
### Time vs n

### Depth vs n

### Comparisons vs n

### Summary Table
![summary.png](summary.png)

---

## 📝 Summary

- **Theory = Practice**:
    - MergeSort & Closest Pair → O(n log n).
    - QuickSort → O(n log n) average, faster in practice.
    - Select → O(n), but constants make it slower than QuickSelect.

- **Differences**:
    - QuickSort worst-case O(n²), but random pivot avoids it.
    - Constants matter: cut-off speeds up MergeSort, cache helps QuickSort.
    - Closest Pair efficient thanks to “7–8 neighbors” rule.  
