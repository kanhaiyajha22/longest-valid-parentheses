# Longest valid parentheses

Given a string of up to 30,000 parentheses, print the length of its longest contiguous well-formed substring.

## Run with Java

```sh
javac LongestValidParentheses.java
echo ')()())' | java LongestValidParentheses
```

The example prints `4`. Input `(()` gives `2`, and an empty line gives `0`.

## Approach

The stack stores indices of unmatched opening parentheses above a boundary initially set to -1. An unmatched closing parenthesis resets the boundary. After a match, the distance to the new stack top gives the length of the longest valid suffix ending at the current position.

Each character takes constant time, so the algorithm uses O(n) time and O(n) auxiliary space.

## Testing and AI assistance

OpenAI ChatGPT generated the Java implementation and ran the tests. The solution was checked against a brute-force reference for every parentheses string of length 0 through 15 and tested on a fully nested 30,000-character input.
