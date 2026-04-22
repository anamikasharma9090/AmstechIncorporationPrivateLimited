package com.mycompany.amstechconstructionprivatelimited;
public class Plot {
    private double breadth;
    private double length;

    public Plot(double breadth, double length) {
        this.breadth = breadth;
        this.length = length;
    }

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }
    public double getArea(){
        return length*breadth;
        
    }
    
}