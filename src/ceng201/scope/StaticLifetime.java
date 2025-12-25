package ceng201.scope;

public class StaticLifetime {

    static int counter = 0; // static variable (shared)

    public void incrementCounter() {
        counter++;
        System.out.println("Counter value: " + counter);
    }

    public static void main(String[] args) {
        System.out.println("Initial static counter: " + StaticLifetime.counter);

        StaticLifetime obj1 = new StaticLifetime();
        obj1.incrementCounter(); // 1

        StaticLifetime obj2 = new StaticLifetime();
        obj2.incrementCounter(); // 2
    }
}
