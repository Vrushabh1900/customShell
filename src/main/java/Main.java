import java.io.File;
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
                    Boolean isFile = false;
                    String cmd = command.substring(5).trim();

                    if(cmd.equals("echo") || cmd.equals("exit") || cmd.equals("type"))
                    {System.out.println(cmd+" is a shell builtin"); 
                continue;}

              
                String path = System.getenv("PATH");
                String[] directories = path.split(File.pathSeparator);

                    for (String dir : directories) {
                        File file = new File(dir, cmd);

                        if (file.exists() && file.canExecute()) {
                         System.out.println(cmd + " is " + file.getAbsolutePath());
                         isFile = true;
                         break;
                        }
                    }


          
             if( !isFile )
                    System.out.println(cmd+": not found");
                }
            else
                System.out.println(command+": command not found" );
            
        }
    
    }
}
