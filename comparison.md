# Comparison of Implementations

All implementations provide identical functionality:

| Language     | Dependencies | Input Handling          | Error Handling | Notes |
|--------------|--------------|-------------------------|----------------|-------|
| Python       | None        | input(), int()          | try/except     | Simple, interactive |
| Java         | None        | Scanner                 | hasNextInt()   | Compiled, robust |
| JavaScript   | Node.js     | readline                | parseInt/isNaN | Async callbacks |
| C            | gcc         | fgets/scanf             | scanf return   | Compiled, low-level, added #include <string.h> for strcspn |

**Performance:** C fastest/lowest memory; Python/JS interpreted. Java balanced.

**File Sizes (approx, placeholders):**
- Python: ~300 bytes
- Java: ~500 bytes
- JS: ~600 bytes
- C: ~400 bytes

Benchmarks: Run each 1000x and time (manual for now).
