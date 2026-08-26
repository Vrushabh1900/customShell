import java.util.Scanner;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;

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
            else if(command.trim().startsWith("type") )
            {
                if(command.substring(5).trim().equals("echo") || command.substring(5).trim().equals("exit") || command.substring(5).trim().equals("type"))
                    System.out.println(command.trim().substring(5)+" is a shell builtin");
                else
                    System.out.println(command.trim().substring(5)+": not found");
                }
            else
                System.out.println(command+": command not found" );
            
        }
    
    }
}
