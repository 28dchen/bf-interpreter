import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class MemoryTape3D {
    // initialize the tape
    private ArrayList<Integer> tape;
    private int pointer;
    private HashMap<String, Integer> memory;
    private int x,y,z;
    private int maxX,maxY,maxZ;
    public MemoryTape3D(int size){
        memory = new HashMap<>();
        x = 0;
        y = 0;
        z = 0;
        maxX = size;
        maxY = size;
        maxZ = size;
    }
    public String getCord(int x, int y, int z){
        return x + "," + y + "," + z;
    }
    public String getCurrentCord(){
        return getCord(x,y,z);
    }
    // MemoryTape operation
    public void increment(){
        int pointer = memory.getOrDefault(getCurrentCord(), 0) + 1;
        if(pointer > 255){
            pointer = 0;
        }
        memory.put(getCurrentCord(), pointer);
    }
    public void decrement(){
        int pointer = memory.getOrDefault(getCurrentCord(), 0) - 1;
        if(pointer < 0){
            pointer = 255;
        }
        memory.put(getCurrentCord(), pointer);
    }
    public void left(){
        x--;
        if(x < 0){
            throw new IndexOutOfBoundsException("Pointer below 0");
        }

    }
    public void right(){
        x++;
        if(x >= maxX){
            x = 0;
            y++;
            if(y >= maxY){
                y = 0;
                z++;
                if(z >= maxZ){
                    throw new IndexOutOfBoundsException("Out of Z");
                }
            }
        }
    }
    public void up(){
        y++;
        if(y >= maxY){
            throw new IndexOutOfBoundsException("Out of Y");
        }
    }
    public void down(){
        y--;
        if(y < 0){
            throw new IndexOutOfBoundsException("Y below 0");
        }
    }
    public void forward(){
        z++;
        if(z >= maxZ){
            throw new IndexOutOfBoundsException("Out of Z");
        }
    }
    public void backward(){
        z--;
        if(z < 0){
            throw new IndexOutOfBoundsException("Z below 0");
        }
    }
    public int getValue(){
        return memory.getOrDefault(getCurrentCord(), 0);
    }
    public void setValue(int value){
        memory.put(getCurrentCord(), value);
    }
}
