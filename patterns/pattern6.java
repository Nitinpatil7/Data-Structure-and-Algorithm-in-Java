package patterns;

public class pattern6 {
    public static void main(String []args){
        int n = 5 ; 
       
        for(int i = 1; i <= n ; i++  ){
            for(int j = i , num = 1 ; j <= n ; j++ , num++){
                System.out.print(num);
            }
           
            System.out.println();
        }
    }
    
}

//timecomlexity = O(n2) 
//space complaxity = O(1)