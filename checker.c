/* Student Registration Checker in C */
#include <stdio.h>
#include <string.h>

int main() {
    char name[100];
    int units;

    printf("Enter student name: ");
    fgets(name, sizeof(name), stdin);
    name[strcspn(name, "\n")] = 0;  /* Remove newline */

    printf("Enter number of registered units: ");
    if (scanf("%d", &units) != 1) {
        printf("Invalid input. Please enter a number.\n");
        return 1;
    }

    const char* status = (units > 7) ? "Overload - Approval Required" : "Registration Accepted";

    printf("\n--- Final Summary ---\n");
    printf("Student Name: %s\n", name);
    printf("Registered Units: %d\n", units);
    printf("Registration Status: %s\n", status);

    return 0;
}
