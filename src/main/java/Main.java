import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
    
        while(true)
      { System.out.print("$ ");
        Scanner sc = new Scanner(System.in);
        String command = sc.nextLine();

            if(command != null && command.trim().equals("exit"))
                break;
            else if(command.trim().startsWith("echo"))
                System.out.println(command.trim().substring(5));
            else
                System.out.println(command+": command not found" );
            
        }
    
    }
}
