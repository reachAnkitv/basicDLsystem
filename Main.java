import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static String statecode ="KA";
    private static int year=2025;
    private static char f='A';
    private static char s='A';
    private static int num=1;
    static Scanner sc=new Scanner(System.in);
   private static Queue<person> list=new ArrayDeque<>();
   private static ArrayList<person> peopledata=new ArrayList<>();
    static void one(){
        form();
        while (true){
            System.out.println("1.ENTER NEW DATA");
            System.out.println("2.MAIN MENU");
            int x= sc.nextInt();
            if(x==1)form();
            else if(x==2)break;
            else System.out.println("INVALID INPUT");
        }
    }
    static void form(){
        System.out.println("---WELCOME TO FILL FORM---");
        System.out.println("ENTER NAME-");
        sc.nextLine();
        String name=sc.nextLine();
        System.out.println("ENTER AGE");

        int age=sc.nextInt();
        System.out.println("ENTER STATE");
        sc.nextLine();
        String state=sc.nextLine();
        person px=new person(name,age,state);
        list.add(px);
        peopledata.add(px);
        System.out.println("---DATA ENTERED SUCCESSFULLY---");
    }
    static String DLNOgenerator(){
        /// range AA01---ZZ99---((26x26x99)-1)--licensing

        String newdl="";
        String out="";
        if(num>9){
            out=out+f+s+num;

        }
        else{
            out=out+f+s+"0"+num;
        }
        num++;
        if(num>=100){
            if(f=='Z' && s=='Z'){
                System.out.println("NUMBER EXCEEDED THIS YEAR");
                return "";
            }
            else{
                if(s=='Z'){
                    f++;
                    s='A';
                    num=1;
                }else{
                    s++;
                    num=1;
                }

            }
        }
        newdl=newdl+statecode+'-'+out+'-'+year;
        return newdl;
    }
    static void dtestupdation(){
        if(!list.isEmpty()) {
            dtestportal();
            while (true) {
                System.out.println("1.UPDATE NEW DTEST");
                System.out.println("2.MAIN MENU");
                int x = sc.nextInt();
                if (x == 1) {
                    if (!list.isEmpty()) dtestportal();
                    else System.out.println("NOT LISTING");
                }
                else if (x == 2) break;
                else System.out.println("INVALID INPUT");

            }

        }
        else{
            System.out.println("NOT LISTING");
        }

    }
    static void dtestportal(){
        System.out.println("---WELCOME TO TEST UPDATION PORTAL---");
        person x=list.peek();
        System.out.print("NAME-"+x.name+" "+"AGE-"+x.age+" ");
        System.out.print("STATE-"+x.state+" "+"DTEST STATUS-"+x.DTEST+" ");
        System.out.print("DL NO-"+x.DL+" "+"COUNTRY-"+"INDIA");
        System.out.println();
        System.out.println("DTEST STATUS ENTER-");
        sc.nextLine();
        String enteredstatus=sc.nextLine();
        if(enteredstatus.equals("y")){
            x.DTEST=true;
            x.DL=DLNOgenerator();
        }
        list.poll();
        System.out.println("DTEST FOR "+x.name+" UPDATED SUCCESSFULLY");
    }
    public static void main(String[] args) {
        while(true){
            System.out.println("----------WELCOME TO DL OFFICE---------");
            System.out.println("1.FILL FORM");
            System.out.println("2.UPDATE DTEST STATUS");
            System.out.println("3.SEE ALL DL DETAILS");
            System.out.println("4.EXIT");
            int inputfromuser=sc.nextInt();
            if(inputfromuser==1){
                one();
            }
            else if(inputfromuser==2){
                dtestupdation();
            }
            else if(inputfromuser==3){
                for(int i=0;i< peopledata.size();i++){
                    person x=peopledata.get(i);
                    System.out.print("NAME-"+x.name+" "+"AGE-"+x.age+" ");
                    System.out.print("STATE-"+x.state+" "+"DTEST STATUS-"+x.DTEST+" ");
                    System.out.print("DL NO-"+x.DL+" "+"COUNTRY-"+"INDIA");
                    System.out.println();

                }
            }
            else if(inputfromuser==4)break;
            else System.out.println("INVALID INPUT");


        }
    }
}