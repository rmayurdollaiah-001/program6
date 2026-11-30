
public class AppTest {

    public static void main(String[] args) {

        int a = 20;
        int b = 20;

        int sum = a + b;

        System.out.println("Testing Java Application.");
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
        System.out.println("Calculated sum: " + sum);

        if (sum == 341) {
            System.out.println("Test Passed Successfully!");
        } else {
            throw new RuntimeException("Test failed.");
        }

        System.out.println("Java Application Executed Successfully.");
    }
}
