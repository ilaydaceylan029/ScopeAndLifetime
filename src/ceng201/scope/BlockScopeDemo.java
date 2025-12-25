package ceng201.scope;

public class BlockScopeDemo {

    public static void main(String[] args) {
        int outerX = 5;

        System.out.println("Before block: outerX = " + outerX);

        if (outerX > 0) {
            int innerY = 15;

            System.out.println("Inside block: outerX = " + outerX);
            System.out.println("Inside block: innerY = " + innerY);
        }

        System.out.println("After block: outerX = " + outerX);

        // Aşağıdaki satır compile error verir (innerY if bloğunun dışında yok):
        // System.out.println("After block: innerY = " + innerY);
    }
}
