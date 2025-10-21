import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Markuses budget: ");
        int budget = sc.nextInt();

        System.out.print("How many keyboards: ");
        int n = sc.nextInt();
        int[] keyboards = new int[n];
        System.out.println("Input price keyboards: ");
        for (int i = 0; i < n; i++) {
            keyboards[i] = sc.nextInt();
        }

        System.out.print("How many USBs: ");
        int m = sc.nextInt();
        int[] usbs = new int[m];
        System.out.println("Input price USBs: ");
        for (int i = 0; i < m; i++) {
            usbs[i] = sc.nextInt();
        }

        int result1 = Tastaura_USB.cheapestKeyboard(keyboards);
        int result2 = Tastaura_USB.expensiveAll(keyboards, usbs);
        int result3 = Tastaura_USB.expensiveOnBudgetUSB(usbs, budget);
        int result4 = Tastaura_USB.getMaxMoneySpent(keyboards, usbs, budget);

        System.out.println("The Cheapest USB is: " + result1);
        System.out.println("The Most expensive USB or Keyboard is: " + result2);
        System.out.println("The Most Expensive USB on budget is: " + result3);

        if (result4 == -1) {
            System.out.println("Markus can't afford both.");
        } else {
            System.out.println("The maximu sum: " + result4);
        }

        sc.close();
    }
}
