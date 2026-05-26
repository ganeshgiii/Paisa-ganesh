//import java.util.*;
// public class variables {
//
//
//     public static void main(String[] args){
//         int a=90,b=90;
//         int c=a+b;
//         System.out.println(c);
//         double re=7.14,yu=6.15;
//         System.out.println(re+yu);
//         Scanner pg= new Scanner(System.in);
//         int n=pg.nextInt();
//         for(int i=0;i<n;i++) {
//             System.out.println(yu);
//             if (i == 7) {
//                 break;
//             }
//         }
//     }
// }
//
// import java.util.*;
//  public class  first {
//      public static void main(String[]args){
//
//
//
//         long stack=0,rev=0;
//         Scanner pg=new Scanner(System.in);
//         long original=pg.nextInt();
//         long num=original;
//         while(num>0){
//             stack=num%10;
//             rev=rev*10+stack;
//             num=num/10;
//           //  System.out.println(rev);
//         }
//          System.out.println(rev);
//          System.out.println(original);
//
//          if(rev==original)
//          {
//              System.out.println("Its a palindrome");
//          }
//          else{
//              System.out.println("its not a palindrome");
//      }}
//          }
//

//import variables.happy;


public class  yoyo {
    //private static Object a;

    public static void  main(String[] args) {
        /*long ui=634567890;
        int rev=0;
        //int count =0;
        while(ui>0){
            ui=ui/10;
            rev++;           //number of digits
        }
        System.out.println(rev);

    }
        int a=78;
        System.out.println(a);
        happy go= new happy();
        int yu=happy.fuik();             //
        System.out.println(yu);
     */
      /*  int a=6,b=1,n=0;
        n=a;
            for(int i=1;i<=n;i++){
            b=b*i;

           // System.out.println(a);
        }
            System.out.println(b);
*/
   /*     int a=897,b=0,c=0;
        while(a>0){
            b=a%10;
            //int c=b;
            c=c+b;
            a=a/10;
            //System.out.println(c); its a sum of digits.
        }
        System.out.println(c);
*/
/*
        int a=1232,b=0,c=0;
        int d=a;
       while(a>0){
          b=a%10;
          c=c*10+b;
          a=a/10;
        }
       System.out.println(c);
       if(d==c){
           System.out.println("Its a palindrome");
       }
       else{
           System.out.println("Its not a palinf=drome");
       }
*/
/*
          int a=6,b=1,c=0;
          for(int i=1;i<=10;i++){
              c=a*i;
              System.out.println(" 6"+ "x" + i +"= "+c);// tableeeees
          }
*/
  /*      int n=11;
         for(int i=1;i<n;i++){
             System.out.println(i);
         }
         int n=1;
        for(int i=10;i>=n;i--){
            System.out.println(i);
        }
        for(int i=2;i<=100;i+=2){
            System.out.println(i);
        }
        for(int i=1;i<100;i+=2){
            System.out.println(i);
        }
        //Find sum of first N natural numbers
        int n=10;
        int a=0;
        for(int i=1;i<=n;i++){
            a+=i;
        }
        System.out.println(a);
      int a=0,b=4;
        a=b;
        for(int i=1;i<a;i++){     fact of number
            b*=i;
        }
        System.out.println(b);
       int a=78,x;
        for(int i=1;i<=10;i++){          //table of  number
            x=a*i;
            System.out.println(a+"x"+i+"="+x);
        }
        //Print square of numbers from 1 to N
        int a,b=17;
        for(int i=2;i<=b;i++){
            a=i*i;
            System.out.println("Square root of "+i+" is "+a );
        }
        int a=23,b=45,c=90;
        if(a>=b&&a>=c){
            System.out.println(a+"Is greater among 3 numbers");
        }
        else if(b>=a&&b>=c){
            System.out.println(b+"Is greater among 3 numbers");
        }
        else{
            System.out.println(c+"Is greater among 3 numbers");
        }
        int a,b,c,h,r,y=0,k=3;
        Scanner pg=new Scanner(System.in);
        for(int i=0;i<k;i++) {
            y = pg.nextInt();
            System.out.println(y);
        }
        //int y;
        System.out.println(y);

        int a,b,n=4;
        for(int i=1;i<=n;i++){         //printing pattern

            for(int j=1;j<=i;j++){
                System.out.print("*");
             //   System.out.println("\n");
            }
            System.out.print("\n");
        }

        //reverse a number
        int a=3456,b=0,c=0;
        while(a>0){
            b=a%10;//remainder is in b.
            c=c*10+b;
            a=a/10;
            //System.out.println(c);
        }
        System.out.println(c);
        int a=345675,c=0;
        while(a>0){
            int b=a%10;
             c+=1;      // count number of digits
             a=a/10;
        }
        System.out.println(c);
        }
        int a=19345,c=0;
        while(a>0){
            int b=a%10;
            c+=b;                //sum of digits
            a/=10;
        }
        System.out.println(c);

        int a=58945,b=0,c=0;
        int v=a;
        while(a>0){
            b=a%10;
            c=c*10+b;
            a/=10;
        }
        if(v==c) {
            System.out.println("Palindrome");
        }
        else{
            System.out.println("it s not");
        }
        int pg=7654,h=1;
        while(pg>0){
            int gf=pg%10;     //product of digits
            h*=gf;
            pg/=10;
        }
        System.out.println(h);
        Scanner pg=new Scanner(System.in);
            int x=0;
            int y=pg.nextInt();
            while(y>0){
                x=y%10;
                if(x==0){
                    System.out.println(x +" is zero");
                    break;                               // break when number has zero.
                }
                else {
                    System.out.println(x+"is non zero");
                }
                y/=10;
            }
        }
        int a=5;
        while( a>0){

            int r=3;
            int x=(int)Math.pow(a,r);
            System.out.println(x);
            break;
        }
//Print all digits of a number separately
        int a=345672;

        while(a>0){

            int b=a%10;
            a/=10;
            System.out.println(b);
        }
        Scanner hi=new Scanner(System.in);
        System.out.println("1.Addition");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("5.Modulus");

        int a=hi.nextInt(),b,c,k;

        if(a>5){
            System.out.println("Invalid option");
        }
       else
       {
            // System.out.println("Enter the  numbers");
            System.out.println("Enter the  numbers you wanna perform the operations");
        }
        int y=hi.nextInt();
        int h=hi.nextInt();
        switch (a)
        {
            case 1:
                b=y+h;
                System.out.println("Result : "+b);
                break;
            case 2:
                b=y-h;
                System.out.println("Result : "+b);
                break;
            case 3:
                b=y*h;
                System.out.println("Result : "+b);
                break;
            case 4:
                b=y/h;
                System.out.println("Result : "+b);
                break;
            case 5:
                b=y%h;
                System.out.println("Result : "+b);
                break;

            default:

                System.out.println("Not a valid option");
        }
       // System.out.println("Enter the  numbers");   // MENU DRIVEN CALCULATOR
        //int y=hi.nextInt();
       // int h=hi.nextInt();
*/
/*
        Scanner hi=new Scanner(System.in);

        System.out.println("1.Addition");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("5.Modulus");
        int k=hi.nextInt();
        if(k<=5) {
            do {
                int a = k;
                System.out.println("Enter inputs");
                //int a=hi.nextInt();
                int y = hi.nextInt(), b, h = hi.nextInt();
                switch (a) {
                    case 1:
                        b = y + h;
                        System.out.println("Result : " + b);
                        break;
                    case 2:
                        b = y - h;
                        System.out.println("Result : " + b);
                        break;
                    case 3:
                        b = y * h;
                        System.out.println("Result : " + b);
                        break;
                    case 4:
                        b = y / h;
                        System.out.println("Result : " + b);
                        break;
                    case 5:
                        b = y % h;
                        System.out.println("Result : " + b);
                        break;
                    default:
                        System.out.println("Not a valid option");

                }

            }
            while (k <= 5);
        }
        else{
            System.out.println("Invalid input");
        }
*/
//Ask user repeatedly for password until correct.
 /*       Scanner pg = new Scanner(System.in);
        String paisa = "HappyTrip";
       String pswrd =pg.nextLine();

        while(!paisa.equals(pswrd)) {
            System.out.println("Please re enter password");
            pswrd=sup();
        }
        if(paisa.equals(pswrd)){

            System.out.println("Password is correct");
        }
    }
    static  String sup() {

        Scanner pg = new Scanner(System.in);
        System.out.println("Enter your password");
        return pg.nextLine();
    }
*/
        /*
        //Print numbers from 1 to N using do-while
        int i=1;
        Scanner pg=new Scanner(System.in);
        int n=pg.nextInt();
        do
        {
            System.out.println(i);
            i++;
        }
        while (i<=n);
*/
        /*
        //Make a simple ATM menu:
        //Deposit
        //Withdraw
        //Check balance

        System.out.println("Ente the pascode");
        Scanner hi=new Scanner(System.in);

        String pswrd=hi.nextLine();
        String paisa="itspass";
        String pswr = "";

        do{
            System.out.println("Dopist");
            System.out.println("Withdraw");
            System.out.println("Check balance");
            System.out.println("Exit");
            break;
        }
        while(pswrd.equals(paisa));
        if(!pswrd.equals(paisa)){
            System.out.println("Please re enter password");
            Scanner pg=new Scanner(System.in);
            pswr=pg.nextLine();

        }
        pswrd=pswr;


            //Keep asking user for a positive number

        Scanner fg=new Scanner(System.in);
        System.out.println("Enter a numer ");
        int g=fg.nextInt();

        while(g<=0){

            System.out.println("Please enter only positive number ");
            Scanner hi=new Scanner(System.in);
            int j=hi.nextInt();
            g=j;
        }
        System.out.println(g);


        //Build a number guessing game


        Scanner hi= new Scanner(System.in);
        int yu= 2346;
        System.out.println("Guess the number ");

        int num = hi.nextInt();
        while(!Objects.equals(yu,num)){
            System.out.println("Wrong Guess .. one more");
            Scanner ui=new Scanner(System.in);
            int j=ui.nextInt();
            num=j;
        }
        if(num==yu){
            System.out.println("Your guess is write");
        }
        else{
            System.out.println("Your guess is right");
        }
*/
        //VPrint multiplication tables continuously until user exits
/*
        Scanner pg=new Scanner(System.in);
        System.out.println("Enter the number you wanna do multiplication operation");
        int a=pg.nextInt();
        int b;
        for(int j=a;j<10;j++) {

            for (int i = 1; i <= 10; i++) {
                b = a * i;
                System.out.println(a + "x" + i + "=" + b );
            }
        }

*/

        /*
        Acceptance criteria
1.While adding items to cart it should ask for quantity - how many biryanis you want to add

2.After selecting item instead of saying successful it should show the item name and quantity added

3.after each item selection it should show the entire cart until now wt items got added
    so that its easier for customer to know whats added till now
         */











    }}