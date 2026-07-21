package patterns;

public class pattern18 {
    public static void main(String[] args) {
        int n = 5;
        for(int i = 1 ; i <= n ; i++ ){
            char ch = (char)('A' + n-i);
            char end = (char)('A'+ n-1);
            for(char c = ch ; c <= end ; c++ ){
                System.out.print(c);
            }
            System.out.println();
        }
    }
    
}
