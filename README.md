# Recursive Fractal Tree Generator

This is a simple Java Swing project for the CS 2334 extra credit assignment.

## What it does

- Opens a GUI window.
- Draws a recursive fractal tree.
- Lets the user choose recursion depth.
- Lets the user choose branch angle.
- Generates a new randomized tree when the button is clicked.

## How to run

Compile:

```bash
javac FractalTreeGenerator.java
```

Run:

```bash
java FractalTreeGenerator
```

## Important code idea

The main recursive method is:

```java
private void drawTree(Graphics2D g, int x1, int y1, double currentAngle, int currentDepth, double length)
```

It:

1. Stops when `currentDepth <= 0`.
2. Draws one branch from `(x1, y1)` to `(x2, y2)`.
3. Calls itself twice for the left and right smaller branches.
4. Adds small random changes to the angle and length so each tree looks different.
