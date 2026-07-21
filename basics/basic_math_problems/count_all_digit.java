public class count_all_digit{
    public static int countdigit(int n){
        int cnt = 0;

        while(n > 0){
            cnt = cnt + 1;

            n = n/10;

        }
        return cnt;
    }
    public static void main(String[] args) {
        int num = 77586;
        System.out.println("N : " + num);
        int digits = countdigit(num);
        System.out.println("Number of Digits in Num: " + digits);
    }
}