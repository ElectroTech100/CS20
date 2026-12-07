package CRT;

public class CRT {

}
/*CRT - Answers are bolded
 
2. Explain the diference between method declaration
and method body.
Declaration defines the methos name, input, output etc, and the body has the code
3. What type of keyword is used to change the
access level of a method?
The access modifier
4. What is another word used for describing the
access level of a method?
Visibility
5. Explain the scope of each of the variables in the
code below:
public class ScopeExample {
public static void method1() {
int var3;
for (int var4 = 0; var4 < 2; var4++) {
var3 += 1;
}
}
}
public static void main(String[] args) {
int var1;
for (int var2 = 0; var2 < 5; var2++) {
method1();
}
}
Variable (Var 3) Scope: It’s scope is method1
Varable (Var4) Scope: Its scope is inside method1’s for loop
Variable (Args) Scope: in “main” not accesible through Method1
Variable (Var1) Scope: in “Main”s body
Variable (Var2) Scope: Same as Var4, only this time in Main’s for loop
6. Write a method declaration for each of the following
descriptions:
a) A class method named getVowels that can be
called by any other method, requires a String
parameter, and returns an integer value.
Public static int getVowels(String)
b) A class method named extractDigit that can
be called by any other method, requires an
integer parameter, and returns an integer
value.
Public static int extractDigit (int )
c) A class method named insertString that can
be called by any other method, requires a
String parameter and an integer parameter,
and returns a String parameter.
Public static String insertString(String, int )
7. a) How does the compiler distinguish one
method from another?
The method signature helps to distinguish
b) Can two methods in the same class have the
same name? Explain.
Yes, if they have di􀆯erent parameter lists
8. a) What is the return statement used for?
To end the function
b) How many values can a return statement
send back to the calling statement?
1
c) How is the declaration of a method returning
a value di􀆯erent from the declaration of
a method that does not return a value?
If they use a return or not.
9. Find and explain the error in the code below:
public class MethodCallExample {
public static int doSomething() {
return(5);
}
}
public static void main(String[] args) {
int num;
doSomething();
num = doSomething();
}
11. Determine if each of the following are true or
false. If false, explain why.
a) Breaking a task down into methods is called
procedural abstraction.
True
b) A method call consists of the method declaration
in an assignment statement.
False. Should have () after
c) A void method must return a value.
False, void doesn’t return value
d) An access modifier declares the return type
of a method.
False. It manages where method can be accessed from.
e) The keyword static declares a method is a
class method.
True
f) Method parameters are enclosed by braces
({}).
False. Should be () I believe
g) Local variables can be used by any method
in a class.
False, can be used only in specific ones when they are declared
h) The value of an argument passed to a method
can be changed in an assignment statement
in the method.
False, it only changes local value
i) Method overloading means that an application
contains more than 10 methods.
False, not the meaning of overloading. It means to have multiple methods, same name
but dif params.
j) The return statement is used to send a value
back to the calling statement.
True
k) The precondition of a method states the data
types of the method’s parameters.
False , the method header states.
l) The postcondition of a method describes the
way the method accomplishes its task.
False. It is the action after(post) the task finishes.
*/
