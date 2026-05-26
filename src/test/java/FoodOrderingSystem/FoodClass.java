package FoodOrderingSystem;

import java.util.*;

public class FoodClass {
    static ArrayList<FoodClass> list=new ArrayList<>();
    int qnt,subtotal=0;
    public static void main (String []args){
        System.out.println("Workking??");
        Scanner sc=new Scanner(System.in);
        boolean choi=true ;


        do{
            System.out.println("\n\n\n=========================================");
            System.out.println("    Welcome to my Project Food Ordering System  ");
            System.out.println("=========================================");
            System.out.println("1.Show Menu");
            System.out.println("2.Order food");
            System.out.println("3.View cart");
            System.out.println("4.Checkout");
            System.out.println("5.Exit");
            //System.out.println("");
            Menu sg=new Menu();

            int choice = sc.nextInt();
            ArrayList<Integer> cost=new ArrayList<>();
            switch(choice){
                case 1:

                    String men=sg.show();
                    System.out.println(men);
                    break;
                case 2:
                    System.out.println(sg.show());
                    Food ku = new Food();
                    while(true) {
                        System.out.println("\n\nEnter food Id  from above menu to Add to cart :");
                        String nam= ku.cst(sc);

                        int cst = ku.cst;
                        //int qnty=ku.qnt;


                        System.out.println("Enter no.of "+nam+" you wannna Add:");
                        int qnty=sc.nextInt();


                        FoodClass jijo = new FoodClass(nam, cst,qnty);
                        list.add(jijo);
                        System.out.println("Your Cart Items are: \n");
                        int carttotal=0;


                        for (int i = 0; i < list.size(); i++) {
                            System.out.println(list.get(i).toString());

                        }
                        //System.out.println("Total : "+carttotal);


                        System.out.println("Successfully added");


                        System.out.println("Press no to end the order ||Press anything to continue : ");
                       // Scanner woo = new Scanner(System.in);

                        sc.nextLine();
                        String opt2 = sc.nextLine();

                        if (opt2.equalsIgnoreCase("no")) {
                            System.out.println("Your current cart items are");
                            for (int i = 0; i < list.size(); i++) {
                                System.out.println(list.get(i).toString());
                                carttotal=carttotal+(list.get(i).qnt*list.get(i).cst1);
                            }
                            System.out.println("Total : "+carttotal);


                            break;
                        }

                    }




                    break;
                case 3:
                    if(list.isEmpty()){
                        System.out.println("Your cart is empty .");
                    }
                    else {
                        System.out.println("Your Cart Items are: \n");

                        for (int i = 0; i < list.size(); i++) {
                            System.out.println(list.get(i).toString());
                        }
                    }
                    break;
                case 4:

                    int juliet=billgntion();

                    System.out.println("\nYour Total bill after 10% discount is  : "+juliet+"Rs\n\n");

                    break;
                default:
                    System.out.println("\nHappy Ending ... see yaa !!");
                    return;
            }

        }
        while(choi);
    }
    int cst1;
    String name ;
    FoodClass(String nam, int cst, int qnty){
        this.name=nam;
        this.cst1=cst;
        this.qnt=qnty;
    }
    @Override
    public String toString() {
        subtotal=cst1*qnt;
        return "Item :  "+ name+
                "Quantity :  "+qnt+
                "\nCost :  "+cst1+"x"+qnt+":"+cst1*qnt+
                "\nSubTotal :"+subtotal;
    }
    int getCst1(){
         return cst1;
    }
    static int pay=0;
    static int billgntion(){
        for(int i=0;i<list.size();i++){
           pay=pay+list.get(i).getCst1();
        }
        int kim =pay*10/100;
        pay=pay-kim;
        return pay;
}
}
