package com.mycompany.amstechconstructionprivatelimited;

public class AmstechConstructionPrivateLimited {

    public static void main(String[] args) {
        Plot p1 = new Plot(20, 20);
        Estimation.print1(p1);
        Office O1 = new Office(25, 10);
        Estimation.print2(O1);
        Flat F1 = new Flat(250);
        Estimation.print3(F1);
    }
}
