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
-

What was fixed:
-

What you learned:
-

Commit message:
-

---

## Final Reflection

- How did AI responses change across prompts?
- How did testing affect your changes?
- What did version control help you understand?