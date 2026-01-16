public class day_3_operator  {
    public static void main(String[] args) {
        // int x = 2 ,y = 5;
        // int exp1 = (x * y / x);
        // int exp2 = (x * ( y/x));
        // System.out.println(exp1);   
        // // 5
        // System.err.println(exp2);
        // // 4


        // int x = 200, y = 50, z = 100;
        // if (x > y && y > z){
        //     System.out.println("HELLO");
        // }
        // if(z > y && z < x){
        //     System.err.println("JAVA");
        // }
        // if((y+200) < x && (y+150) < z){
        //     System.err.println("HELLO JAVA");
        // }

        // IT IS GOING TO PRINT JAVA ONLY  2ND STATEMENT

        // int x ,y ,z ;
        // x = y = z =2;
        // x+=y;
        // y-=z;
        // z/=(x+y);
        // System.err.println(x + " " + y + "  "+ z);
        // // x = 4, y = 0 ,z = 0 


        // int x = 9 ,y =12;
        // int a = 2,b = 4, c = 6;
        // int exp = 4/3 * (x + 34) + 9 * (a + b * c) + (3 + y * (2 + a)) / (a + b*y);
        // System.err.println(exp);
        // 278
        
        int x = 10, y = 5;
        int exp1 = (y * (x / y + x / y));
        int exp2 = (y * x / y + y * x / y);
        System.out.println(exp1);
        // 20
        System.out.println(exp2);
        // 20

    }


}
