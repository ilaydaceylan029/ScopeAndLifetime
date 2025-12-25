package ceng201.scope;

public class VariableTest {

    int instanceVar = 10; // instance variable

    public void printInstanceVar() {
        System.out.println("Instance variable inside method: " + instanceVar);

        int localVar = 5; // local variable
        System.out.println("Local variable inside method: " + localVar);
    }

    public static void main(String[] args) {
        VariableTest obj = new VariableTest();
        obj.printInstanceVar();

        // Aşağıdaki satır compile error verir (localVar burada yok):
        // System.out.println(obj.localVar);
    }
}
