    
public class ChapterFiveDrill{





5.3      public static void main(String[]args){

 int sum = 0;

for (int count = 1; count <= 99; count += 2) {

sum += count;

}

}

}




5.1  for, while
b. after
c. switch
d. continue
e. && (conditional AND)
f. false.
g. static.










5.2
a. False. The default case is optional. If no default action is needed, then there’s no need
for a default case
b. False. The break statement is used to exit the switch statement. The break
statement is not required for the last case in a switch statement.
c.False. Both of the relational expressions must be true for the entire expression to be true when using the && operator
d. True
e. True
f. False.  The switch statement does not provide a mechanism for testing ranges of values,
so every value that must be tested should be listed in a separate case label.
g. True.










5.4
a) Error: The semicolon after the while header causes an infinite loop, and there’s a missing left brace.
Correction: Replace the semicolon by a {, or remove both the ; and the }.
b) Error: Using a floating-point number to control a for statement may not work, because
floating-point numbers are represented only approximately by most computers.
Correction: Use an integer, and perform the proper calculation to get the values you desire, as in:
1 for (k = 1; k != 10; k++) {
2 System.out.println((double) k / 10);
3 }
c) Error: The missing code is the break statement in the statements for the first case.
Correction: Add a break statement at the end of the statements for the first case. This
omission is not necessarily an error if you want the statement of case 2: to execute every
time the case 1: statement executes.
d) Error: An improper relational operator is used in the while’s continuation condition.
Correction: Use <= rather than <, or change 10 to 11.








5.5 four elements of counter-controlled iterations are; 
i. counter initialization: Give the counter its starting value
ii. loop-continuation condition: Check whether the loop should continue running
iii. counter increment (or decrement): Change the counter after each iteration
iv. loop body: The statement that are executed repeatedly.








5.6 Compare and contrast the while and for iteration statements.
while loop are usually used when the number of repetitions is not known in advance
While for loop are commonly used when the number of repetitions is known.







5.7. If you need to execute the body of a loop at least once, would it be better to use a do…while
statement or a while statement?
Yes, it is better to use a do...while statement when you need the body of a loop to execute at least once.








5.8. Compare and contrast the break and continue statements.
Break completely terminates the loop while continue skips the current iteration.






5.9. Find and correct the error(s) in each of the following segments of code:
a) while (i = 1; i <= 10, i+)
System.out.println(i);
corrected errors
int i = 1;
while (i <= 10) {
    System.out.println(i);
    i++;
}
b).





