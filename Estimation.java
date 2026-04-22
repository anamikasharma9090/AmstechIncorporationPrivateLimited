/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.amstechconstructionprivatelimited;

/**
 *
 * @author sc
 */
public class Estimation {

    public static void print1(Plot p1) {
        System.out.println("length = " + p1.getBreadth());
        System.out.println("breadth  = "  + p1.getLength());
        System.out.println("area = " + p1.getArea());
        System.out.println("totalprice = " + Operation.getpriceofPlot(p1));
        System.out.println("registry chargesc= " + Operation.getRegistryChargeofPlot(p1));
        System.out.println("green tax = " + Operation.getGreenTaxofPlot(p1));
        System.out.println("society maintanance =  "+ Operation.getMaintanance(p1));
        System.out.println("total price of plot = " + Operation.getTotalPrice(p1));
    }

    public static void print2(Office O1) {
        System.out.println("length = " + O1.getLength());
        System.out.println("breadth = " + O1.getBreadth());
        System.out.println("area  = " + O1.getAreaofOffice());
        System.out.println("total price = " + Operation.getpriceofOffice(O1));
        System.out.println("registry charges = " + Operation.getRegistryChargeOfOffice(O1));
        System.out.println("greentax= " + Operation.getGreenTaxofOffice(O1));
        System.out.println("society maintanance = "+ Operation.getMaintananceofOffice(O1));
        System.out.println("total cost of office = " + Operation.getTotalPriceofOffice(O1));
    }

    public static void print3(Flat F1) {
        System.out.println("area = " + F1.getAreaofFlat());
        System.out.println("total price = " + Operation.getPriceofFlat(F1));
        System.out.println("registry charges = " + Operation.getRegistryChargesOfFlat(F1));
        System.out.println("greentax = " + Operation.getGreentaxofFalt(F1));
        System.out.println("society maintance = " + Operation.getMaintananceofFlat(F1));
        System.out.println("total cost of flat = "+ Operation.gettotalPriceofflat(F1));
    }
}
