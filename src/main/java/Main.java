public class Main {

    // This class is here as an example, but you probably should write your code
    // in more clearly-named classes. Although if you want to have this Main class
    // "kick off" your program, that's fine too.
    public static void main(String[] args) {
        // test code for memorytape
        MemoryTape tape = new MemoryTape(10);
        tape.right();
        tape.decrement();
        System.out.println(tape.getValue());
        tape.left();
        tape.visualizer();
    }

}
