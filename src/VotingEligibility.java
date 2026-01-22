import java.util.Scanner ;
public class VotingEligibility {
     
     public static boolean isEligible() {
        Scanner sc = new Scanner(System.in) ;
        System.out.println("enter your age: ");
        int age = sc.nextInt();
        return age>=18;
     }
}