import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
       
        System.out.print("$ ");
        Scanner sc = new Scanner(System.in);
        String command = sc.nextLine();
        if(command != null)
            System.out.println(command+": command not found");
    }
}
