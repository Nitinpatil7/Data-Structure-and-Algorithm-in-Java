package patterns;

public class pattern20 {
    public static void main(String[] args) {
        int n = 5; 

        for(int i = 1; i<= 2 * n -1 ; i++ ){
            int stars;
            int space;

            if(i <= n){
                stars = i;
                space = 2 * ( n - i);
            }else{
                int row = i - n;
                stars =  n - row ;
                space = 2 * row;  
            }

            for (int j = 1; j <= stars ; j++){
                System.out.print("*");
            }
            for(int j = 1 ; j <= space ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j<= stars ; j++){
                System.out.print("*");
            }

            System.out.println();
        }
    }
    
}
