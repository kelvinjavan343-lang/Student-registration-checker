# Student Registration Checker in Python

name = input("Enter student name: ")
try:
    units = int(input("Enter number of registered units: "))
except ValueError:
    print("Invalid input. Please enter a number.")
    exit(1)

status = "Overload - Approval Required" if units > 7 else "Registration Accepted"

print("\n--- Final Summary ---")
print(f"Student Name: {name}")
print(f"Registered Units: {units}")
print(f"Registration Status: {status}")
