public class FeatureMessage {
    public static void showMessage(boolean eligible){
        if(eligible) {
            System.out.println("You are eligible to vote");
        } else {
            System.out.println("You are not eligible to vote");
        }
    }
}