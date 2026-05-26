package StudentManagementSystem;
import java.util.*;
public class Student {
    public static void main(String[] args){
        Scanner pg=new Scanner (System.in);
        int h;
        ArrayList<Student> list =new ArrayList<>();
        do{
            System.out.println("\n\n\n\nWelcome to my project 'STUDENT MANAGEMENT SYSTEM'\n\n\n\n");
            System.out.println("\n\n=================================");
            System.out.println("Choose your Option From Following");
            System.out.println("=================================");
            System.out.println("1.Show Student details");
            System.out.println("2.View all Students data");
            System.out.println("3.Update Student data");
            System.out.println("4.Add new Student data");
            System.out.println("5.Delete student data");
            System.out.println("6.Exit\n\n");       //System.out.println("");
            h=pg.nextInt();
            switch(h){
                case 1:

                    System.out.println("Enter the Student id you wanna see");
                    Scanner jo=new Scanner(System.in);
                    int id= jo.nextInt();
                    //String newid= String.valueOf(id);
                    Boolean gud=false;
                    for(int i=0;i<list.size();i++)
                    {
                        if(id==list.get(i).getid()){
                           System.out.println(list.get(i).toString());
                            gud=true;
                            break;
                        }
                    }
                    if(gud) {


                    }
                    else{
                        System.out.println("Id is incorrect,Please re enter correct id:");
                        id = jo.nextInt();
                    }
                    //System.out.println(list.get(0));
                    break;
                case 2:

                    for (int i = 0; i < list.size(); i++) {
                    if(list.isEmpty()){
                        System.out.println("List is empty");
                    }
                    else{
                        //String ko=list.get(i).toString();
                        System.out.println(list.get(i).toString());
                    }
                    }
                    break;
                case 3:

                    Scanner pop= new Scanner (System.in);
                    System.out.println("Enter student Id to update the profile");
                    //String newname=pop.nextLine();
                    int neworg=pop.nextInt();
                    for(int i=0;i<list.size();i++){
                        if(neworg==list.get(i).getid()){
                            int j=i;
                            pop.nextLine();
                            System.out.println("Enter new name to update : ");
                            String nayanam=pop.nextLine();
                            System.out.println("Enter new Id : ");
                            int newid = pop.nextInt();
                            pop.nextLine();
                            System.out.println("Enter Location : ");
                            String newloc=pop.nextLine();
                            System.out.println("Enter contact details : ");
                            long newph=pop.nextLong();
                            pop.nextLine();
                            Student jiju=new Student(nayanam,newid,newloc,newph);
                            list.set(i,jiju);
                            System.out.println("Successfully Updated");
                            break;
                        }
                    }
                    break;
                case 4:

                    Scanner hi = new Scanner(System.in);
                    System.out.println("Enter Student name : ");
                    String name1=hi.nextLine();
                    int id1=0;
                        try {
                            System.out.println("Enter Student ID : ");
                            id1 = hi.nextInt();
                            hi.nextLine();
                        }
                        catch (InputMismatchException e) {
                            System.out.println("Re Enter in correct format : ");
                            System.out.println(e);
                            hi.nextLine();
                            id1 = hi.nextInt();
                            hi.nextLine();
                        }
                    System.out.println("Location : ");
                    String loc=hi.nextLine();
                    System.out.println("Phone no :");
                    long phno=hi.nextLong();
                    System.out.println("\n\nSuccessfully saved");
                    Student jiju=new Student(name1,id1,loc,phno);
                    list.add(jiju) ;
                    break;
                case 5:
                    Scanner poop= new Scanner (System.in);
                    System.out.println("Enter student Id to delete the profile");

                    int delting=poop.nextInt();
                    for(int i=0;i<list.size();i++){
                        if(delting==list.get(i).getid()){
                            list.remove(i);
                            System.out.println("Deleted successfully");
                            break;

                        }}
                    break;
                case 6:
                    System.out.println("Bad Choice !!! GoodByee");
                    break;
                default :

                    System.out.println("Invalid input");
                    break;
            }
        }
        while(h<6);
    }


    String name1 ;
    int id1;
    String loc;
    long phno;
    Student(String name1,int id1,String loc,long phno){
        this.name1=name1;
        this.id1=id1;
        this.loc=loc;
        this.phno=phno;
    }
     int getid(){
        return id1;
    }
    public String toString(){
        return "\nName :"+ name1+
                "\nId :"+ id1+
                "\nLocatiom :"+loc+
                "\nContact :"+phno;
    }
}











