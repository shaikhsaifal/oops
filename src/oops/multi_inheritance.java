package oops;

class A {
    public void Amethod() {
        System.out.println("Method of A class!");
    }
}

class B extends A {
    public void Bmethod() {
        System.out.println("Method of B class!");
    }
}

class C extends B {
    public void Cmethod() {
        System.out.println("Method of C class!");
    }
}

public class multi_inheritance {
    public static void main(String[] args) {
        C c1 = new C();
        c1.Amethod();
        c1.Bmethod();
        c1.Cmethod();
    }
}
