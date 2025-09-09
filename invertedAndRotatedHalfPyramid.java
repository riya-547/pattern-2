public class invertedAndRotatedHalfPyramid {
    public static void RotatedPyramid(int rows , int coloumns){
        for(int i = 1;  i <= rows; i++){
            for(int j = 1 ; j <= coloumns - i; j++ ){
                System.out.print("  ");
                
            }
            for(int j = 1 ; j <= i; j++){
                System.out.print("* ");
            }
            
            System.out.println();
        }
    }
    public static void main(String[] args) {
        RotatedPyramid(7 , 7);
    }
}
