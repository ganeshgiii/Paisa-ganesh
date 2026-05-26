package FoodOrderingSystem;
import java.util.*;

public class Food {
    public int id2;
    public int qnt;
    int cst=0;
    String name ="";
    String cst(Scanner sc) {
       // System.out.println("Enter food Id  from above menu to add to cart :");

        //Scanner hi = new Scanner(System.in);
        id2 = sc.nextInt();





        //id2=list.get(0);
        switch (id2) {
            case 1:
                name ="Chicken Biryani";
                cst = 250;
                break;
            case 2:
                name ="Chicken Fried Rice";
                cst = 220;
                break;
            case 3:
                name ="Chicken Curry";
                cst = 260;
                break;
            case 4:
                name ="Mutton Biryani";
                cst = 320;
                break;
            case 5:
                name ="Coke ";
                cst = 40;
                break;
            case 6:
                name ="Sprite ";
                cst = 40;
                break;
            case 7:
                name ="Water Bottle ";
                cst = 20;
                break;
            case 8:
                name ="Ice Cream";
                cst = 80;
                break;
            case 9:
                name ="Gulab Jamun ";
                cst = 60;
                break;
            default:
                System.out.println("Invalid option.");
        }
return name;
}
}
