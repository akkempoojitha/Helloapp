public class HelloApp {
    public static void main(String[] args) {

        String names;


        if (args.length > 0) {
            names = String.join(", ", args);
            System.out.println("Hello, " + names + "!");
        } else {
            System.out.println("Hello, World!");
        }
    }
}
