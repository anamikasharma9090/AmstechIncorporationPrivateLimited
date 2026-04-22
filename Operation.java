/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.amstechconstructionprivatelimited;

/**
 *
 * @author sc
 */
public class Operation {
//for plot 

    public static double getpriceofPlot(Plot p1) {
        return p1.getArea() * Rate.PlotRate;
    }

    public static double getRegistryChargeofPlot(Plot p1) {
        return (getpriceofPlot(p1) * Rate.RegistryCharge) / 100;

    }

    public static double getGreenTaxofPlot(Plot p1) {
        return (getpriceofPlot(p1) * Rate.GreenTax) / 100;
    }

    public static double getMaintanance(Plot p1) {
        return (getpriceofPlot(p1) + Rate.societyMaintanance);
    }

    public static double getTotalPrice(Plot p1) {
        return (getpriceofPlot(p1) + getGreenTaxofPlot(p1) + getRegistryChargeofPlot(p1)+getMaintanance(p1));
    }

// for office
    public static double getpriceofOffice(Office O1) {
        return O1.getAreaofOffice() * Rate.OfficeRate;
    }

    public static double getRegistryChargeOfOffice(Office O1) {
        return ((getpriceofOffice(O1) * Rate.RegistryCharge) / 100);
    }

    public static double getGreenTaxofOffice(Office O1) {
        return ((getpriceofOffice(O1) * Rate.GreenTax) / 10);
    }

    public static double getMaintananceofOffice(Office O1) {
        return (getpriceofOffice(O1) + Rate.societyMaintanance);
    }

    public static double getTotalPriceofOffice(Office o1) {
        return (getpriceofOffice(o1) + getGreenTaxofOffice(o1) + getRegistryChargeOfOffice(o1));
    }
//for flat

    public static double getPriceofFlat(Flat F1) {
        return F1.getAreaofFlat() * Rate.flatRate;
    }

    public static double getRegistryChargesOfFlat(Flat F1) {
        return ((getPriceofFlat(F1) * Rate.RegistryCharge) / 100);
    }

    public static double getGreentaxofFalt(Flat f1) {
        return ((getPriceofFlat(f1) * Rate.GreenTax) / 10);

    }

    public static double getMaintananceofFlat(Flat F1) {
        return (getPriceofFlat(F1) + Rate.societyMaintanance);
    }

    public static double gettotalPriceofflat(Flat f1) {
        return (getGreentaxofFalt(f1) + getMaintananceofFlat(f1) + getRegistryChargesOfFlat(f1) + getPriceofFlat(f1));
  

}}
