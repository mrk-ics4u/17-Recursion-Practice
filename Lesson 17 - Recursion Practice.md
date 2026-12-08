# Lesson 17 - Recursion Practice

Each of the following problems can be solved with recursion, since the problem can be broken down into smaller versions of itself.

For each problem:

1. **Identify the base case.** This is when the recursion stops, and this step answers itself.
2. **Identify the recursive case.** What the next step down has to look like.
3. **Write the code and test it out!**

Write your answers to 1 and 2 on paper (or in a comment) before you write any code.

---

## Problem 1: Sum Up To n

Write a recursive method that takes a positive integer `n` and returns the sum of all integers from 1 to `n`.

```
sumUpTo(5) = 15    (5 + 4 + 3 + 2 + 1)
```

| | Your answer |
|---|---|
| Base case | |
| Recursive case | |

---

## Problem 2: Multiply

Write a recursive method that multiplies two numbers, using the fact that multiplication is just repeated addition.

```
multiply(4, 3) = 12    (4 + 4 + 4)
multiply(4, 0) = 0     (4 added zero times)
```

| | Your answer |
|---|---|
| Base case | |
| Recursive case | |

---

## Recursion on an ArrayList

The next problem involves `ArrayList`. Remember that:

- `.size()` gives the length of the ArrayList
- `.get(index)` gives you the item at an index
- `.remove(index)` removes the item at an index (and also returns it, if you want to use it)


---

## Problem 3: Sum a List

Write a recursive method that adds all elements in an `ArrayList` of `Integer`s.

```java
ArrayList<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
```

```
sumList(numbers) = 60    (10 + 20 + 30)
```

| | Your answer |
|---|---|
| Base case | |
| Recursive case | |

---

## Try It Yourself

Write all three methods in `RecursionDrills.java`.


