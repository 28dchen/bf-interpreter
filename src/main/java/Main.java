import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    // This class is here as an example, but you probably should write your code
    // in more clearly-named classes. Although if you want to have this Main class
    // "kick off" your program, that's fine too.
    public static void main(String[] args) throws IOException {
        if(args.length == 0){
            System.out.println("Please provide a file");
        }
        String filename = args[0];
        String code = new String(Files.readAllBytes(Path.of(filename)));
        BrainfuckInterpreter interpreter = new BrainfuckInterpreter(300000);
        interpreter.run(code);
    }
}
