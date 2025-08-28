public class Main {
    public static void main(String[] args) {
        int[] nums = new int[] {1,2,5,6,7,8};
        int target = 11;

        for (int i = 0; i < nums.length; i++) {
            boolean istarget = false;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println("Результат: " + nums[i] + " + " + nums[j] + " = " + target);
                    istarget = true;
                    break;
                }
            }
            if (istarget) {
                break;
            }
        }
        System.out.println("Программа завершена!");

    }
}