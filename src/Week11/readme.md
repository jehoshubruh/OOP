# Soal 1
## 1.1 Output
PS C:\Users\LENOVO\Documents\School\OOP\src>  & 'C:\Users\LENOVO\.vscode\extensions\redhat.java-1.59.0-win32-x64\jre\25.0.5.1-win32-x86_64\bin\java.exe' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'C:\Users\LENOVO\AppData\Roaming\Code\User\workspaceStorage\7ab6585a0583db644d483ee213ca1a2f\redhat.java\jdt_ws\src_bae2601e\bin' 'Week11.one' 
A
C
D
E
PS C:\Users\LENOVO\Documents\School\OOP\src> 

## 1.2 Explanation
B wasn't printed out because there's an error before it can print B

# Soal 2
## 2.1 
Exception in thread "main" **java.lang.ArithmeticException**: / by zero
        at Week11.two.main(two.java:7)

## 2.2
Exception in thread "main" **java.lang.NullPointerException**: Cannot invoke "String.length()" because "name" is null
        at Week11.two.main(two.java:10)

## 2.3
Exception in thread "main" **java.lang.NumberFormatException**: For input string: "sepuluh"
        at java.base/java.lang.NumberFormatException.forInputString(Unknown Source)
        at java.base/java.lang.Integer.parseInt(Unknown Source)
        at java.base/java.lang.Integer.parseInt(Unknown Source)
        at Week11.two.main(two.java:12)

## 2.4
Exception in thread "main" **java.lang.ArrayIndexOutOfBoundsException**: Index 5 out of bounds for length 2
        at Week11.two.main(two.java:15)

# Soal 3
## 3.1 2 kesalahan dalam code
- InputMismatchException is catched last
- catches will get stuck in a loop before you can enter the next age

## 3.2 Explanation
- Specific exceptions (like InputMismatchException) must be catched first before Exception, because Exception catches all errors making specific exceptions unreachable
- the previous input is still stored and must be cleared with a sc.nextLine()

## 3.3 Correction
```java
package Week11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class three {
    
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);

        while(true){

            try{

                System.out.print("Enter age: "); int age = sc.nextInt();
                System.out.print("Age: " + age + "\n");
                break;

            } 

            catch(InputMismatchException e){

                System.out.print("Must be a number\n");

            }

            catch(Exception e){

                System.out.print("error\n");

            }

            finally{

                sc.nextLine();

            }

        }

    }

}
```

# Soal 4
## 4.1 Code
```java
package Week11;
import java.util.Scanner;

public class four {
    
    public static void main(String args[]){

        Scanner in = new Scanner(System.in);
        int saldo, amount;

        while(true){

            try{

                System.out.print("Enter saldo: "); saldo = in.nextInt();
                System.out.print("Enter amount: "); amount = in.nextInt();

                tarikSaldo(saldo, amount);
                break;

            }

            catch (Exception e){

                System.out.println(e.getMessage());

            }

        }

    }

    public static void tarikSaldo(int saldo, int amount) throws Exception{

        try{

            if (amount <= 0)
                throw new Exception("Jumlah penarikan harus lebih dari 0\n");

            if (amount > saldo)
                throw new Exception("Saldo tidak mencukupi\n");

            System.out.print("Penarikan berhasil. Sisa saldo: " + (saldo - amount));

        }

        catch (Exception e){

            throw e;

        }

    }

}
```


# Soal 5
## 5.1 Code
```java
package Week11;
import java.util.InputMismatchException;
import java.util.Scanner;

public class five {
    
    public static void main(String args[]){

        int a,b;

        while(true){

            try{

                Scanner in = new Scanner(System.in);

                System.out.print("Input value A: "); a = in.nextInt();
                System.out.print("Input value B: "); b = in.nextInt();

                if(b == 0)
                    throw new ArithmeticException();

                break;

            }

            catch (InputMismatchException e){

                System.out.print("Please input a whole number.\n\n");

            }

            catch (ArithmeticException e){

                System.out.print("B cannot be 0.\n\n");

            }

            finally{

                System.out.print("=== Operation finished ===\n\n");

            }

        }

    }

}
```