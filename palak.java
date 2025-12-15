/*Inheritance
to inherit properties and behaviour form one class( parent class or super class to another class(child or sub class).
*/
class A{
    int a,b;
    A(int a,int b){
        this.a=a;
        this.b=b;
    }
    void m1(){
        System.out.print("m1");
    }

      class Main3{
        public static void main(String args[]){
            A a1=new A(5,4);
            System.out.print(a1.a);
            a1.m1();
        }
      }

