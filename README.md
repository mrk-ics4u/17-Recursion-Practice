# ICS 4U0 — Lesson 17 Practice: Recursion

## Exercise

`src/RecursionDrills.java` has three methods to write. Its `main` is finished: it reads the inputs, calls each method, and prints the results.

Write the body of each method from its Javadoc:

1. **`sumUpTo(n)`** returns the sum of all integers from 1 to `n`. `sumUpTo(5)` returns `15` (5 + 4 + 3 + 2 + 1).
2. **`multiply(a, b)`** multiplies two numbers using only addition. `multiply(4, 3)` returns `12` (4 + 4 + 4), and `multiply(4, 0)` returns `0`.
3. **`sumList(list)`** adds all the numbers in an `ArrayList<Integer>`. For `[10, 20, 30]` it returns `60`. An empty list adds up to `0`.

Everything you need is from Lesson 17:

- a **base case** that answers without calling the method again,
- a **recursive case** that calls the method on a **smaller** problem,
- using the result of the recursive call to **finish the job**.

- **All three methods must be recursive. No `for` or `while` loops** inside them (a test checks).
- **Don't change `main` or the method headers.**
- For each method, write down the base case and the recursive case before you write any code.

---

## Input

| Line | Value | Type |
|------|-------|------|
| 1 | `n` for `sumUpTo` | whole number (at least 1) |
| 2 | `a` for `multiply` | whole number |
| 3 | `b` for `multiply` | whole number (at least 0) |
| 4 | the list for `sumList` | whole numbers separated by spaces |

Example input:

```
5
4
3
10 20 30
```

---

## Output

For the example input above, the program must print **exactly**:

```
sumUpTo(5) = 15
multiply(4, 3) = 12
sumList([10, 20, 30]) = 60
```

`main` already prints the labels, so each method only has to return the right number.

---

## Testing

- Test your code yourself first.
- Open the **Testing** panel from the sidebar (flask icon) and click ▶ **Run Tests**.

A green check next to a test means it passed; a red X means it failed and will show you the expected vs. actual output.
