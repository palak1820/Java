class A{
    static int a;
    final int b=6;
    void m1(){
        System.out.println("m1");
    }
}
class First{
    public static void main(String[] args) {
        A a1=new A();
        System.out.println(a1.b);
    }
}

