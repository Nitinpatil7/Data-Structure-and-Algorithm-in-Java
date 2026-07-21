public class reverse_digit {

    public static int reverse(int x) {
        long num = Math.abs((long) x);
        int revnum = 0;

        while (num != 0) {
            int lastdigit = (int) (num % 10);

            if (revnum > (Integer.MAX_VALUE - lastdigit) / 10) {
                return 0;
            }

            revnum = (revnum * 10) + lastdigit;
            num = num / 10;
        }

        return (x < 0) ? -revnum : revnum;
    }

    public static void main(String[] args) {
        int nums = -123;

        System.out.println("Num: " + nums);

        int revnum = reverse(nums);

        System.out.println("Reverse of Num: " + revnum);
    }
}