import java.util.ArrayList;
import java.util.Collections;

public class MemoryTape {
    // initialize the tape
    private ArrayList<Integer> tape;
    private int pointer;
    public MemoryTape(int size){

        tape = new ArrayList<>(Collections.nCopies(size, 0));
        pointer = 0;
    }
    // MemoryTape operation
    public void increment(){
        tape.set(pointer, tape.get(pointer)+1);
        if(tape.get(pointer) > 255){
            tape.set(pointer, 0);
        }
    }
    public void decrement(){
        tape.set(pointer, tape.get(pointer)-1);
        if(tape.get(pointer) < 0){
            tape.set(pointer, 255);
        }
    }
    public void left(){
        pointer--;
        if(pointer < 0){
            throw new IndexOutOfBoundsException("Pointer below 0");
        }

    }
    public void right(){
        pointer++;
        if(pointer >= tape.size()){
            throw new IndexOutOfBoundsException("Pointer exceed tape size");
        }
    }
    public int getValue(){
        return tape.get(pointer);
    }
    public void setValue(int value){
        tape.set(pointer, value);
    }
    public void visualizer(){
        StringBuilder tapeString = new StringBuilder();
        int pointerPosition = 0;
        for(int i = 0; i < tape.size();i++){
            String cell = "[" + tape.get(i) + "]";
            if(i < pointer){
                pointerPosition += cell.length();
            }else if(i == pointer){
                pointerPosition += cell.length()/2;
            }
            tapeString.append(cell);
        }
        // print
        System.out.println(tapeString.toString());
        System.out.println(" ".repeat(pointerPosition) + "^");
    }
}
