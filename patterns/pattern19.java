package patterns;

public class pattern19 {
    public static void main(String[] args) {
        int n = 5;

        for(int i = 1 ; i <= n *2 ; i++ ){
            int stars; 
            int space;

            if( i <= n ){
                stars = n - i + 1;
                space = 2 * (i-1); 
            }else{
                int row = i - n ;
                stars = row;
                space =  2 * (n - row); 
            }

            for(int j = 1 ; j <= stars ; j++ ){
                System.out.print("*");
            }

            for(int j =1 ; j <= space ; j++){
                System.out.print(" ");
            }

            for(int j = 1 ; j <= stars ; j++){
                System.out.print("*");
            }
            System.out.println();
        }

         

    }
    
}
