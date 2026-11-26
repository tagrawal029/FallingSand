# Falling Sand

A falling sand simulation in Java. You pick a material and draw it onto the grid, and each particle moves based on simple rules. Sand falls and sinks through water, water spreads out to the sides, metal stays where you put it, and acid floats upward.

## Files

- `SandLab.java` has the grid and the rules for how each particle moves.
- `SandDisplay.java` draws the grid and handles the mouse and the material buttons.

The `SandLab/` and `SandDisplay/` folders hold copies of the same two files.

## Run it

```bash
javac SandLab.java SandDisplay.java
java SandLab
```
