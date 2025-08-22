import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите кол-во массива");
        int n = sc.nextInt();
        int[] massive = new int[n];
        System.out.println("Теперь заполните массив:");
        for (int i = 0; i < n; i++)
            massive[i] = sc.nextInt();

        System.out.println("Введите целевую сумму");
        int target = sc.nextInt();

        two_sums(massive, target);

    }

    public static void two_sums(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                System.out.printf("Результат: %d + %d = %d\n", nums[left], nums[right], sum);
                return;
            }else if (sum < target)
                left++;
            else
                right--;
        }
    }
}