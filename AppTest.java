public class AppTest {
    public static void main(String[] args) {
        int a = 121;
        int b = 220;
        int sum = a + b;

        System.out.println("Testing Java Application.");
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
        System.out.println("Calculated sum: " + sum);

        if (sum == 30) {
            System.out.println("Test passed.");
        } else {
            throw new RuntimeException("Test failed.");
        }
    }
}

