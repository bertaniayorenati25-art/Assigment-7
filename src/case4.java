import java.util.Scanner;

public class case4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print(" input name: ");
        String name = sc.nextLine();


        for (int i=1; i <=name.length(); i ++) {
            System.out.println(name.substring(0,i).toUpperCase());
           
            sc.close();
        }

    }
    
}
