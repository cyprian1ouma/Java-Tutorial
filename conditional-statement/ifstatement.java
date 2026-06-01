class ifstatement{
    public static void main(String[] args) {
         int x = 20;

         if(x < 10){
            System.out.println("Hello there!"); 
         }else{
            System.out.println("Byee!");
         }

        //  if-else statement  
        int m = 10;
        int y = 10;

        if(m > y){
            System.out.println("Value "+ m +" is greater than value "+ y);
        }else if(y > m){
            System.out.println("Value "+ y +" is greater than value "+ m);
        }else{
            System.out.println("Value "+ m +" is equal to value "+ y);
        }
      
       
    }
}