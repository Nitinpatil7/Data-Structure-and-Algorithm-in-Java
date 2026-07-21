package patterns;

public class pattern17 {

    public static void main(String[] args) {
        int n = 4;
       

        for (int i = 1; i <= n; i++) {
             char c = 'A';
            for (int s = 1; s <= (n - i); s++ ) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2 * i - 1); j++) {
                
                if(j < i){
                    System.out.print(c);
                    c++;
                }else{
                    System.out.print(c);
                    c--;
                }
            }
            System.out.println();
        }
    }

}

//timecomlexity =  
//space complaxity = 
