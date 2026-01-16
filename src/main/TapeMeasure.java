package main;

public class TapeMeasure {
    
    private double currLength;

    public TapeMeasure() {
        currLength = 0;
    }

    public void extend(double length) {
        currLength += length;
    }

}
