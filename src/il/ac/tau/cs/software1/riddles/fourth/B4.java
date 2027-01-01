package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {
    private String[] arr;
    private int index;
    private int k;

    public B4(String[] arr, int k) {
        this.arr = arr;
        this.index = 0;
        this.k = k;
    }

    @Override
    public boolean hasNext() {
        return index < arr.length * k;
    }

    @Override
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String current = arr[index % arr.length];
        index++;
        return current;
    }
}
