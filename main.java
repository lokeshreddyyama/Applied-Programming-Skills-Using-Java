/*1.public class main {
    public static void main(String[] args) {
     System.out.println("Hello World!");   
    }
    }*/


/*2.How to declare class and object
public class main {
    int x;
    public static void main(String[] args) {
        main Myobj=new main();
Myobj.x=40;
System.err.println("value of x is:" +Myobj.x);
    }
}*/


/*3.Overriding of existing value
public class main {
    int x=10;
    public static void main(String[] args) {
    main Myobj=new main();
    Myobj.x=40;
    System.out.println(Myobj.x);
    }
    }*/

   /*4. Implementation of Constructor
   public class main {
    int x;
    public main(int y){
        x=y;
    }
    public static void main(String[] args){
        main Myobj=new main(5);
        System.out.println(Myobj.x);
    }
   }*/

 /*5.Creating a Method
  public class main {
    static void Mymethod() {
        System.out.println("Hello World!");
    }
    public static void main(String[] args) {
        Mymethod();
    }}*/
 

 /*6.This Keyword
 public class main {
    int x;
    public main(int x) {
        this.x=x;
    }
    public static void main(String[] args){
        main myobj=new main(5);
       System.out.println( myobj.x);
    }
 }*/

/*7.Another Example of Constructor
public class main{
    int x;
    public main(){
        x=5;
    }
    public static void main(String[] args){
        main myobj=new main();
        System.out.println(myobj.x);
    }
}*/

/*8.Another Examle for THIS Keyword
public class main{
    String myname;
    int age;
    public main(String myname,int age){
        this.myname=myname;
        this.age=age;
    }
    public static void main(String[] args){
main myobj=new main("LOKESH",21);
System.out.println("my name is" +myobj.myname+"and my age is"+myobj.age);
    }
}*/

/*9.Primitive Datatypes
public class main {
    int age=25;
    double salary=501.5;
char grade='a';
boolean isemployee=true;
public static void main(String[] args){
main obj=new main();
System.out.println("Age is" + obj.age + "Salary is" + obj.salary + "Grade is" + obj.grade + "is Employee" + obj.isemployee);
}
}*/



/*10.Encapsulation
public class main {
  public static void main(String[] args) {
    person myObj = new person();
    myObj.setName("John");
    System.out.println(myObj.getName());
  }
}*/

/*11.Scanner for Charecter
import java.util.Scanner;
public class main {
public static void main(String[] args){
    Scanner myobj=new Scanner(System.in);
    char x=myobj.next().charAt(0);
    System.out.println(x);
}
}*/

/*12.Scanner for Integer
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner myobj=new Scanner(System.in);
        int x=myobj.nextInt();
System.out.println(x);
}
}
*/


/*13.Inheritance
 class hello {
public void person(){
    System.out.println("I'm lokesh form kurnool");
}
}
class world extends hello {
    public void human(){
        System.out.println("hello all of you");
    }
}
public class main{
    public static void main(String[] args) {
        world myobj=new world();
        myobj.person();
        myobj.human();
    }
}*/



/*Polymorphism
class Addition {
    int z;
    public void add(int x, int y) {
        z = x + y;
        System.out.println("Addition result: " + z);
    }
}

class Subtraction extends Addition {
    int a;
    public void sub(int b, int c) {
        a = b - c;
        System.out.println("Subtraction result: " + a);
    }
}

class Multiplication extends Addition {
    int d;
    public void mul(int e, int f) {  
        d = e * f;
        System.out.println("Multiplication result: " + d);
    }
}

public class main {  
    public static void main(String[] args) {
        Addition myObj = new Addition();
        myObj.add(10, 20);  
        
        Subtraction subObj = new Subtraction(); 
        subObj.sub(30, 10);  
        
        Multiplication mulObj = new Multiplication();    
        mulObj.mul(4, 8);    
    }
}*/


/*Another example for Polymorphism
class Addition {
    int z;
    public void add(int x, int y) {
        z = x + y;
        System.out.println("Addition result: " + z);
    }
}

class Subtraction extends Addition {
    public void sub(int x, int y) {  
        z = x - y;
        System.out.println("Subtraction result: " + z);
    }
}

class Multiplication extends Subtraction {
    public void mul(int x, int y) {  
        z = x * y;
        System.out.println("Multiplication result: " + z);
    }
}
public class main {  
    public static void main(String[] args) {
        Multiplication mulObj = new Multiplication();
        mulObj.add(4, 8);
        }
        }*/

/*Abstraction
abstract class person {
    public abstract void mymethod();
    static void student(){
        System.out.println("Hello World!");
    }
}
class students extends person{
    public void mymethod(){
        student();
        System.out.println("Hello lokesh");
    }
}
public class main {
    public static void main(String[] args){
        students s=new students();
        s.mymethod();
    }
}*/