public class Playground {
    public static void main(String[] args){
        String code = BrainfuckPrograms.head;
        BrainfuckInterpreter3D interpreter = new BrainfuckInterpreter3D(300000);
        interpreter.run(code);
    }
}
