

public class conditionals {
// if statement: Execute a block of code only if a condition evaluates to true.
// if-else statement: Provide an alternate block for when the condition is false.
// if-else if (ladder): Handle multiple conditions sequentially.
// nested if: Place if or if-else blocks within other if conditions.
// switch statement: Select among many code blocks based on the exact value of a variable.
// ternary operator (?:): Compact inline conditional assignment.

public static void main(String[] args) {

    // if statement
    int temperature = 32;
    if (temperature > 30) {
        System.out.println("It's hot outside!");
    }

    // if-else statement
    int age = 15;
    if (age >= 18) {
        System.out.println("Adult");
    } else {
        System.out.println("Minor");
    }

    // if-else if
    int score = 75;
    if (score >= 90) {
        System.out.println("Grade A");
    } else if (score >= 80) {
        System.out.println("Grade B");
    } else {
        System.out.println("Grade C");
    }

    // switch statement
    int day = 2;
    switch (day) {
        case 1: System.out.println("Monday"); break;
        case 2: System.out.println("Tuesday"); break;
        default: System.out.println("Other day");
    }

    // ternary operator
    int marks = 45;
    String result = (marks >= 40) ? "Pass" : "Fail";
    System.out.println(result);


}
}
