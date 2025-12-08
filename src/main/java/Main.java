public class Main {

    // This class is here as an example, but you probably should write your code
    // in more clearly-named classes. Although if you want to have this Main class
    // "kick off" your program, that's fine too.
    public static void main(String[] args) {
        // test code for memorytape
        BrainfuckInterpreter interpreter = new BrainfuckInterpreter(30000);
        String code = BrainfuckPrograms.helloWorld;
        interpreter.run(code);
    }

}
