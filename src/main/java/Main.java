import java.io.File;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        String[] builtin_commands = {"echo", "exit", "type", "pwd"};

        String pathEnv = System.getenv("PATH");

        String separator = File.pathSeparator;
        
        String[] directories = (pathEnv != null) ?  pathEnv.split(separator): new String[0];



        
        
        while(true) {
            System.out.print("$ ");
            System.out.flush();
            
            String command = scanner.nextLine();

            if(command.trim().isEmpty()) continue;;
            
            String[] command_parts = command.split(" ", 2);
            String[] external_command = command.split(" ");

            String command_name = command_parts[0];


            //exit command
            if(command.equals("exit") || command.equals("exit 0")) {
                break;
            }

            // echo command 
            if(command_name.equals("echo")) {
                if (command_parts.length > 1) {
                    String echo_print = command_parts[1];
                    System.out.println(echo_print);
                } else {
                    System.out.println("");
                }
                continue;
            }

            if (command_name.equals("pwd")) {
                String current_path = System.getProperty("user.dir");
                System.out.println(current_path);
                continue;
            }

            // handling type command
            if(command_name.equals("type")) {

                if(command_parts.length < 2) {
                    continue;
                }

                String parameter = command_parts[1].trim();

                boolean is_exist_in_builtin = Arrays.asList(builtin_commands).contains(parameter);

                if(is_exist_in_builtin) {
                    System.out.println( command_parts[1].trim() + " is a shell builtin");
                    continue;
                } 


                boolean is_found = false ;
                for(String dirPath : directories) {
                    File file = new File(dirPath, parameter);

                    if( file.exists() && file.isFile() && file.canExecute()) {
                        System.out.println(parameter + " is " + file.getAbsolutePath());
                        is_found = true;
                        break;
                    }
                }

                if(!is_found) {
                    System.out.println(parameter +": not found");
                }

                continue;
                
            }

            boolean is_found = false;

            for (String dirPath : directories) {
                File file = new File(dirPath, command_name);

                if (file.exists() && file.isFile() && file.canExecute() ) {
                    is_found = true;
                    
                    try {
                        
                        ProcessBuilder program = new ProcessBuilder(external_command);

                        program.inheritIO();

                        Process process = program.start();

                        process.waitFor();

                    } catch (Exception e) {
                        System.out.println("Error executing program: " + e.getMessage());
                    }
                    break;
                }

                
            }
            if (!is_found) {
                System.out.println(command_name +": command not found");
                continue;
            }
        }
        scanner.close();
    }
}
