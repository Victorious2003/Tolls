import java.util.Scanner;

public class EntryLevel4A {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Δήλωση μεταβλητών / πινάκων
        double money;
        String type[] = {"dkl","epiv","fort"};
        Double antitimo[] = {1.20,2.40,3.50};

        // Δέχεται το διαθέσιμο ποσό της κάρτας (έλεγχο εγκυρότητας)
        do{
            System.out.println("Please enter the amount of money you have in your bank account! ");
            money = sc.nextDouble();
        }while(money<0);

        // Δηλώνει και ελέγχει τον τύπο του τροχοφόρου(έλεγχο εγκυρότητας)
        System.out.println("Please enter which vehicle you have!( 1 , 2 or 3 )");
        System.out.println("1. Motorcycle");
        System.out.println("2. Car");
        System.out.println("3. Truck");

        int j = sc.nextInt();
        
        j = j - 1;

        if (j < 0  || j > 2){
            do{
                System.out.println("Please enter a number between 1-3");
                j = sc.nextInt();
            }while(j<0  || j > 2);
        }

        // Εκχωρεί στη μεταβλητή antitimo το αντίτιμο των διοδίων, ανάλογα με τον τύπο του τροχοφόρου    
        System.out.println(type[j]);
        
        if (j == 0){
            System.out.println("Your ticket is " + antitimo[j]);
        }else if (j == 1){
            System.out.println("Your ticket is " + antitimo[j]);
        }else{
            System.out.println("Your ticket is " + antitimo[j]);
        }
        
        // Ελέγχει αν ο χρήστης έχει αρκετά χρήματα και αν δεν του παρουσιάζει τι χρωστάει
        double currentBalance,dept = 0;

        if(money >= antitimo[j]){
            currentBalance = money - antitimo[j];
            System.out.println("You have successfully paid your tolls you are good to go!");
            System.out.println("Your current balance is: " +currentBalance);
        }else if(money == 0){
            System.out.println("You dont have enough money, your dept is: " +antitimo[j]);
        }else{
            dept = antitimo[j] - money;
            System.out.println("You dont have enough money, your dept is: " +dept);
            money = 0;
        }

    sc.close();
    }
}
