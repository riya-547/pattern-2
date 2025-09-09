public class hollowRec {
    public static void hollow_rectangle(int rows , int coloumns){
        for(int i = 1 ; i <= rows; i ++){
            for(int j = 1 ; j <= coloumns; j++){
                if( i == 1 || i == rows || j== 1 || j == coloumns){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
    }
    public static void main(String[]  args){
        // HoOLLOW RECTANGLE
        //Hard coded
        //    for(int i = 1 ; i <= 4 ; i++){
        //     for( int j = 1 ; j <=5 ; j++){
        //         if((i==2 || i ==3) && (j == 2 || j ==3 || j==4)){
        //             System.out.print("  ");
                      
        //         }else{
        //             System.out.print("* " );
        //         }
               
        //     }
        //      System.out.println();
           //}
           hollow_rectangle(4, 50);
    }
}
