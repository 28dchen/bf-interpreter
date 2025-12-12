import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

public class BrainfuckInterpreter3D {
    private MemoryTape3D tape;
    private String code;
    private int pointer;
    private int inputPointer;
    private String input;
    private Map<Integer, Integer> loopMap;

    public BrainfuckInterpreter3D(int tapeSize){
        this.tape = new MemoryTape3D(tapeSize);
        this.pointer = 0;
        this.loopMap = new HashMap<>();
        this.input = "";
    }
    // for setting input
    public void setInput(String input){
        this.input = input;
        this.inputPointer = 0;
    }
    public void executeCommand(char command){
        switch(command){
            case '>':
                tape.right();
                break;
            case '<':
                tape.left();
                break;
            case '+':
                tape.increment();
                break;
            case '-':
                tape.decrement();
                break;
            case '.':
                System.out.print((char) tape.getValue());
                break;
            case ',':
                int input = readInput();
                tape.setValue(input);
                break;
            case '[':
                if(tape.getValue() == 0){
                    // jump to ]
                    pointer = loopMap.get(pointer);
                }
                break;
            case ']':
                if(tape.getValue() != 0){
                    // loop back
                    pointer = loopMap.get(pointer);
                }
                break;
            case '^':
                tape.up();
                break;
            case 'v':
                tape.down();
                break;
            case '/':
                tape.forward();
                break;
            case '\\':
                tape.backward();
                break;
            default:
                // defautly ignore all other commands
                break;


        }
    }
    // read input value
    private int readInput(){
        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.print(">>>");
        String theinput = scanner.nextLine();
        if(!theinput.isEmpty()){
            return theinput.charAt(0);
        }
        return 0;
    }
    private void buildLoopMap(){
        Stack<Integer> stack = new Stack<>();
        for(int i = 0; i < code.length(); i++){
            char c = code.charAt(i);
            if(c == '['){
                stack.push(i);
            }else if(c == ']'){
                // handling mismatched ]
                if(stack.empty()){
                    throw new RuntimeException("Mismatch ]");
                }
                int openbracket = stack.pop();
                loopMap.put(openbracket, i);
                loopMap.put(i, openbracket);
            }
        }
        // if the program is running correctly, it shouldn't have any [
        if(!stack.empty()){
            throw new RuntimeException("Mismatch [");
        }
    }

    // run function
    public void run(String code){
        this.code = code;
        this.pointer = 0;
        this.inputPointer = 0;
        buildLoopMap();
        // run the code
        while(pointer < code.length()){
            char command = code.charAt(pointer);
            executeCommand(command);
            pointer++;
        }
    }
}
