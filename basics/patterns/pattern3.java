package patterns;

public class pattern3 {
    public static void main(String []args){
        int n = 5 ; 
       
        for(int i = 1 ; i <= 5 ; i++ ){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(j);
            }
           
            System.out.println();
        }
    }
    
}

//timecomlexity = n(n+1)/2 + n = O(n2) 
//space complaxity = O(1)