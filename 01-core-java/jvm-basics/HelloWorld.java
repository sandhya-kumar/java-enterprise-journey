

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello from the JVM");
        for (int i = 0; i < args.length; i++) {
            System.out.println("arg " + i + ": " + args[i]);
        }
    }
}