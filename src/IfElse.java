public class IfElse {
    public static void main(String[] args){
        boolean isMale = true;
        String name = " Bob";
        if (isMale) {
            System.out.println("Mr." + name);
        }
        else {
            System.out.println("Ms. " + name);
        }

        boolean isSeniorCitizen = true;
        boolean isAdult = false;
        if (isSeniorCitizen) {
            System.out.println("Hello Senior Citizen");
        } else if (isAdult){
            System.out.println("Hello Adult");
        }
        else {
            System.out.println("Hello Child");


        }
    }
}
