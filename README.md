# Lab 2 - Linear Search in Real Applications

## Overview

This Lab Project demonstrates Linear Search using Java.

The program uses an array of library titles and provides two search methods:

- `findFirst()` - finds the index of the first matching title.
- `countMatches()` - counts how many times a title appears in the array.

## Programs Used

The program uses this local library list:

`[C, Java, DSA, Java, SQL]`

The program tests different search situations, including:

- Target at the first position
- Target at the last position
- Target not found
- Repeated titles
- Adjacent duplicate titles
- Null input handling (null target, null element)
- Manual traces for `Java` and `Python`

## Methods

### findFirst()

`findFirst(String[] items, String target)`

This method checks each element from the beginning of the array using an
indexed `for` loop, so it can report *where* the match was found.

If the target is found, it returns its index.

If the target is not found, it returns `-1`.

If `target` or `items` is `null`, it reports the problem and returns `-1`.

### countMatches()

`countMatches(String[] items, String target)`

This method checks the entire array and counts every occurrence of the target,
using an indexed `for` loop so that every inspected index can be printed.

It returns the total number of matches, or `0` if the target is absent or the
input is `null`.

Both methods compare with `target.equals(items[i])` rather than `==`, so strings
are compared by value and a `null` element in the array cannot cause a
`NullPointerException`.

## Manual Tracing

### Manual Trace for 'C' (findFirst): 
- Index 0: Inspect "C"  Match found! (1st comparison). Stops search and returns index  0. 

### Manual Trace for 'Java' (findFirst):
- Index 0: Inspect "C"  Does not match the target (1st comparison). 
- Index 1: Inspect "Java"  Match found! (2nd comparison). Stops search and returns index 1.

### Manual Trace for 'SQL' (findFirst): 
- Index 0: Inspect "C" (1st comparison).
- Index 1: Inspect "Java" (2nd comparison). 
- Index 2: Inspect "DSA" (3rd comparison). 
- Index 3: Inspect "Java" (4th comparison). 
- Index 4: Inspect "SQL"  → Match found! (5th comparison). Stops search and returns index 4. 

### Manual Trace for 'Python' (findFirst): 
- Index 0: Inspect "C" (1st comparison). 
- Index 1: Inspect "Java" (2nd comparison).
-  Index 2: Inspect "DSA" (3rd comparison).
- Index 3: Inspect "Java" (4th comparison). 
- Index 4: Inspect "SQL" (5th comparison). 
Reaches the end of the list without a match. Returns -1. Total comparisons: 5 (Worst Case). 

### Manual Trace for 'Java' (countMatches):
- Inspects all indices from 0 to 4 sequentially. Matches are found at index 1 and index 3. Total comparisons: 5. Total count: 2

## Evidence Table

| Test Case | Input/Action | Expected | Actual |
|---|---|---:|---:|
| Target at first position | Search for "C" in [C, Java, DSA, Java, SQL]   | 0 | 0 |
| Target at last position | Search for "SQL" in [C, Java, DSA, Java, SQL]   | 4 | 4 |
| Target duplicate  | Search for "Java" using findFirst   | 1 | 1 |
| Target missing | Search for "Python" in [C, Java, DSA, Java, SQL]   | -1 | -1 |
| Count duplicate copies | Count matches for "Java" on the shelf  | 1 | 2 |

## Linear Search

Linear Search checks elements one by one from the beginning of the array.

It works even when the data is unsorted because it does not require the elements
to be arranged in a particular order.

For `findFirst()`, the search stops when the first match is found.

For `countMatches()`, the search must continue until the end because it needs to
count every match.

Loop invariant for `findFirst()`: at the start of each iteration, no element in
`items[0 .. i-1]` matches the target, so returning `i` on a match is safe and
returning `-1` after the loop means no element matched.

## Time Complexity

### findFirst()

- Best case: `O(1)` - target is at the first position.
- Worst case: `O(n)` - target is at the last position or is not found.
- Space: `O(1)`.

### countMatches()

- Best case: `O(n)`
- Worst case: `O(n)`
- Space: `O(1)`.

`countMatches()` always checks the entire array.

## How to Run

Open the terminal in the project folder and run:

    javac LibraryFinder.java
    java LibraryFinder

The classes are in the default package, so no `-cp` or `package` name is needed.

## Files

    DSA-Lab2/
    ├── LibraryFinder.java
    ├── LibraryFinder.class
    └── README.md

## Verification

The program was compiled and executed successfully.

The test cases produced the expected results:

- `C` → index `0`
- `SQL` → index `4`
- `Python` → not found (`-1`)
- `Java` → first occurrence at index `1` and `2` total matches

The program also prints every inspected index during the search.

## Console Log Sample
```
=== Find First Method Test Case ===
Searching for target: "C"
Match found at index 0

Searching for target: "Java"
Match found at index 1

Searching for target: "SQL"
Match found at index 4

Searching for target: "Python"
Target not found in the list 


=== Count Matches Method Test Case ===
Counting matches for target: "Java"
Total matches found for "Java": 2

Counting matches for target: "C"
Total matches found for "C": 1

Counting matches for target: "Python"
Total matches found for "Python": 0


=== Null Safety Demo Test Case ===
Searching for target: "null"
target params is null 
```

## AI Use

AI was used as a programming tutor and assistant during the development of this laboratory activity.

Model used:

**Big Pickle through OpenCode**

AI was used to help with:

- Understanding Linear Search through mini-activities
- Planning the program through pseudocodes
- Explaining the required methods
- Creating and checking test cases


The final program was compiled and tested manually, and the results were compared from the expected results.

### Prompt Used
‘Act as a Java tutor. Help me design pseudocode for Linear Search in Real
Applications. Do not write full code until I explain the algorithm back to you.’

### Adopted Choices

| Choice | Why |
|---|---|
| `findFirst(String[] items, String target)` returning an index | Required method. An index is more information than the element itself, since `items[i]` recovers the title, and `-1` marks absence without a second signal. |
| `countMatches(String[] items, String target)` returning a count | Required method. Counting needs the whole array, so it has no early exit. |
| Early `return i` in `findFirst()` | Once a match is found the answer cannot change, so the remaining comparisons are wasted work. Average work drops from `n` to about `n/2`. |
| Indexed `for` loop in both methods | Needed to print every inspected index and to return a position. |
| `target.equals(items[i])` | Compares text by value, and is safe when an element is `null`. |
| `null` input guards returning `-1` / `0` | Keeps both methods total: they report a result instead of throwing for input a caller can easily pass by mistake. |
| Linear search itself | The list is unsorted, so no ordering assumption can be made. |

### Rejected Choices

| Approach | Why rejected |
|---|---|
| Binary search | Requires sorted data. Sorting costs `O(n log n)` per search and mutates the caller's array, which is worse than one `O(n)` scan. |
| Sort once, then binary search | Only pays off across many searches on data that rarely changes; out of scope for one unsorted library list. |
| `findFirst` returning the `String` (or `null`) | Loses the position and reintroduces `null` as a second "not found" signal, which is exactly what `-1` avoids. |
| `findAll` returning every index | Not part of the required contract, and `countMatches` already answers "how many" without allocating a list. |
| Implementing `countMatches` by calling `findFirst` repeatedly | `findFirst` always restarts at index 0, so the caller needs an offset parameter or re-scans, giving `O(n^2)`. Two loops is simpler and stays `O(n)`. |
| Sentinel linear search (copy the target into a spare slot) | Needs an extra array slot, mutates the caller's data, and in Java requires `try/finally` to restore it. Marginal speed gain for a large correctness risk. |
| `items[i] == target` | Compares references, not text, so equal titles from different sources report "not found". |
| `items[i].equals(target)` | Throws `NullPointerException` when an element is `null`; swapping the operands costs nothing. |
| Enhanced `for` loop in `countMatches()` | Cannot report the index that the per-index tracing needs, so the indexed loop replaced it. |
| Recursive linear search | Adds `O(n)` stack frames and risks `StackOverflowError` on large arrays, with no readability gain over a loop. |
| Throwing `IllegalArgumentException` on `null` input | A valid design, but the expected test results use `-1` / `0`, so the sentinel contract was kept. |



## Viva Questions – Lab 2
Q1. Why does Linear Search work on unsorted data, and when should it be avoided? 

Linear search works by examining elements one by one sequentially from the beginning to the end of the collection. Because it does not depend on any specific ordering, sorting, or structural rules, the arrangement of items in the list does not affect its ability to find a target. It should be avoided when dealing with large datasets that require frequent lookups. Because its time complexity is 𝑂(𝑛) , the search time grows linearly with the size of the dataset, making it slow for massive lists. In such cases, if data can be pre-sorted, Binary Search ( 𝑂(log 𝑛) ) or hash-based structures ( 𝑂(1) ) should be used instead.