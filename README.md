# Longest Valid Parentheses

## Problem
Given a string containing only '(' and ')', find the length of the longest valid (well-formed) parentheses substring.

## Solution 1: Using Stack
- Used Java's Stack Collection.
- Initially pushed `-1` as a base index.
- For every opening bracket, pushed its index.
- For every closing bracket, popped the stack and calculated the valid substring length.
- Updated the maximum length whenever a valid substring was found.

## Solution 2: Without Stack (Two-Pass Approach)
- Used two counters: `open` and `close`.
- First traversed the string from left to right.
- Then traversed the string from right to left.
- Reset counters whenever parentheses became unbalanced.
- Updated the maximum valid substring length.

## Complexity Analysis

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Using Stack | O(n) | O(n) |
| Without Stack | O(n) | O(1) |

## Example

**Input:** `")()())"`

**Output:** `4`

**Explanation:** The longest valid parentheses substring is `"()()"`.

## Key Concepts
- String Manipulation
- Stack Data Structure
- Two-Pass Traversal
- Time and Space Complexity Analysis

## Language
Java
