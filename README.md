# Reflection – AI Number Program Lab

##  Student Name:
Justin Wilson

##  GitHub Repository Link:
(https://github.com/Jaywil24/cmsc115_unit8_lab2)

## Iteration 1

What the AI code does:
-It adds up all the numbers in the array and returns the total (sum).

Tests passed/failed:
-Passed: singleElement. Failed: largestInMixedArray, largestAtStart, allNegativeNumbers, emptyArray.

What surprised you:
-The prompt never said what "result" meant, so the AI guessed sum. One test passed only by coincidence, because the sum of one number is that same number.


Commit message:
-Iteration 1: AI-generated implementation

---

## Iteration 2

What changed:
-The method now finds the largest number in the array instead of adding them up. The AI named the method findLargest, so I renamed it to findResult to match the tests.

What improved:
-4 of 5 tests now pass, including arrays with all negative numbers and the largest value at the start.

What still failed and why:
-emptyArray failed with an ArrayIndexOutOfBoundsException. The code reads values[0] without checking whether the array is empty, so it crashes when there are no elements.


Commit message:
-Iteration 2: largest value implementation

---

## Iteration 3

Final behavior:
-findResult returns the largest number in the array. If the array is empty (or null), it returns Integer.MIN_VALUE instead of crashing.


What was fixed:
-Added a check at the start of the method for an empty array, so it no longer tries to read values[0] when there are no elements.


What you learned:
-AI code can look correct but miss edge cases like an empty array. Tests catch those cases, and a clearer prompt gives better code.


Commit message:
-Iteration 3: final version passing all tests

---

## Final Reflection

- How did AI responses change across prompts?
 The first prompt was vague, so the AI guessed the method should sum the values. The second prompt said exactly what to return, so it gave a correct largest-value method that missed the empty case. The third prompt named the edge case, and the AI handled it.
- How did testing affect your changes?
  The tests showed exactly which cases failed after each iteration, so I knew what to fix next and could confirm when the code was fully correct.
- What did version control help you understand?
  Each commit saved one iteration, so the GitHub history shows how the code improved step by step, and I could compare or roll back any version.