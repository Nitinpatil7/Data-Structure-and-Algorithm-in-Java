package patterns;

public class pattern16 {
    public static void main(String[] args) {
        int n = 5;
        char ch = 'A' ;
        for(int i = 1 ; i <= n ; i++ , ch++){
            for(int j = 1; j <= i ; j++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}
