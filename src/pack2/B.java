package pack2;

import pack1.A;

public class B extends A {
    public static void main(String[] args) {
        B obj = new B();

        obj.display();       //  protected method
        System.out.println(obj.num);  //  protected variable
    }
}