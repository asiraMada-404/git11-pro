package gr.aueb.cf;

public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int sum = add(a, b);
        int sum1 = sub(a, b);
        System.out.printf("Sum: %d", sum);
        System.out.printf("Sum1: %d", sum1);
    }

    public static int add(int a, int b) {
        return a + b;
    }
    public static int sub(int a, int b){
        return a-b;
    }
}
