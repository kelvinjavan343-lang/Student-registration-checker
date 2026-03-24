# Student Registration Checker

This project contains student registration checkers implemented in multiple languages:

- **Python**: `python/checker.py`
- **Java**: `java/Checker.java`
- **JavaScript**: `javascript/checker.js`
- **C**: `c/checker.c`

## Usage (Run independently in respective directories or with full paths)

### Python
```
cd student-registration-checker/python
python checker.py
```

### Java
```
cd student-registration-checker/java
javac Checker.java
java Checker
```

### JavaScript (Node.js required)
```
cd student-registration-checker/javascript
node checker.js
```

### C (MinGW/MSVC gcc required)
```
cd student-registration-checker/c
gcc checker.c -o checker.exe
./checker.exe
```

Each checker:
1. Prompts for student name.
2. Prompts for number of registered units.
3. Validates units is integer.
4. If units > 7: "Overload - Approval Required", else "Registration Accepted".
5. Prints summary.

## comparison.md
See `comparison.md` for details.
