import java.util.*;
public class Main{
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        int i,availpromo;
        Float total=0.00f,subtotal=0.00f,promodiscount;
        String Promocode="";
        promodiscount=0.00f;

        int[] fare = {40, 60, 80, 100};
        String[] rideType = {"UberGo", "UberX", "UberComfort", "UberXL"};

        System.out.println("Available Rides");
        for (i = 0; i < rideType.length; i++) {
            System.out.println((i + 1) + ":" + rideType[i]);
        }
        System.out.println("Enter number to choose your ride");
        i = input.nextInt();
        while (i<1||i>rideType.length) {
            System.out.println("Invalid choice. enter again!");
            i = input.nextInt();
        }
        int distance;
        System.out.println("Enter Distance you want to travel:");
        distance = input.nextInt();


        while (distance<=0) {
            System.out.println("Invalid distance. enter again!");
            distance=input.nextInt();

        }



        subtotal=(float)distance*fare[i-1];
        if (subtotal>2000)
        {
            System.out.println("Discount Granted 10% off");
            subtotal=(float)(subtotal-(subtotal*0.1));
        }
        System.out.println("Do you want to avail any promocode?(YES/NO)");
        Promocode= input.next();
        if(Promocode.equals("yes")||Promocode.equals("YES"))
        {
            System.out.println("Following are available for you.");
            System.out.println("1.1st ride discount");
            System.out.println("2.NEW YEAR DISCOUNT");
            System.out.println("\nEnter your choice");
            availpromo=input.nextInt();
            switch (availpromo)
            {case 1:
            { System.out.println(" Congrats! you have availed 20% of on your 1st ride ");
                promodiscount=(float)(subtotal*0.2);
                break;}
                case 2:
                {System.out.println(" Congrats,you have availed 10% off! ");
                    promodiscount=(float)(subtotal*0.1);
                    break;
                }
                default:
                    System.out.println("Invalid choice, no promocode applied");
            }}
        else promodiscount=0.00f;
        total=subtotal-promodiscount;
        System.out.println("\t RECEIPT\n");
        System.out.println("Ride:"+rideType[i-1]);
        System.out.println("Distance:"+distance+" km");
        System.out.println("Your fare cost per kilometer is:"+ fare[i-1]);
        System.out.println("Subtotal: " + subtotal + " rs");
        System.out.println("Promo Discount: " + promodiscount + " rs");
        System.out.println("Your total ride cost is"+total+"rs");
    }


}