import java.io.File;
import java.util.Scanner;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;

public class Main {
    public static void main(String[] args) throws Exception {
     Scanner sc = new Scanner(System.in);
     
        while(true)
      { System.out.print("$ ");
       String command = sc.nextLine();
        //Boolean isBuiltIn=false,isExec=false;

            if(command != null && command.trim().equals("exit"))
                break;

            else if(command.trim().startsWith("echo ") || command.equals("echo"))
                System.out.println(command.trim().substring(5));

            else if(command.trim().startsWith("type") )
            {
                    Boolean found = false;
                    String cmd = command.substring(5).trim();

                    if(cmd.equals("echo") || cmd.equals("exit") || cmd.equals("type"))
                    {   
                        System.out.println(cmd+" is a shell builtin"); 
                continue;}

              
                String path = System.getenv("PATH");
                String[] directories = path.split(File.pathSeparator);

                    for (String dir : directories) {
                        File file = new File(dir, cmd);

                        if (file.exists() && file.canExecute()) {

                         System.out.println(cmd + " is " + file.getAbsolutePath());
                         found = true;
                         break;
                        }
                    }
                if( !found )
                    System.out.println(cmd+": not found");
                }

                else 
                {   Boolean found = false;
                    String cmd[] = command.trim().split("\\s+");
                    String path = System.getenv("PATH");
                    String[] directories = path.split(File.pathSeparator);

                    for (String dir : directories) {
                        File file = new File(dir, cmd[0]);

                        if (file.exists() && file.canExecute())
                        {
                            found = true;
                        ProcessBuilder pb = new ProcessBuilder(cmd);
                        pb.inheritIO();
                        Process process =pb.start();
                        process.waitFor();
                        
                        }
                }
                        if( !found )
                            System.out.println(command+": command not found");  

                }

                
    
    }
}
}