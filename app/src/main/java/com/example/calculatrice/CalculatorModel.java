package com.example.calculatrice;

import android.util.Log;

import java.util.Objects;

public class CalculatorModel {

    private double operator1;
    private double operator2;
    private String operation;
    private  double res;

    public CalculatorModel() {
        this.operator1 = 0;
        this.operator2 = 0;
        this.res = 0;
    }

    public void calculate() {

        Log.d(" IS AAA iMPOERANT",String.valueOf(this.operator1 * this.operator2));
        Log.d(" IS AA 2 ",String.valueOf(Objects.equals(this.operation, "x")));
        Log.d(" IS AA 23 ",String.valueOf(this.operation.length()));
        switch (operation) {

            case "+" :
                this.res = this.operator1 + this.operator2;
                break;
            case "-" :
                this.res = this.operator1 - this.operator2;
                break;
            case "x" :
                this.res = this.operator1 * this.operator2;
                Log.d(" IS AAA iMPOERANT",String.valueOf(this.res));
                break;
            case "%" :
                this.res = this.operator1 % this.operator2;
                break;
            case "/" :
                try {
                    this.res = this.operator1 / this.operator2;
                } catch (ArithmeticException e){
                    e.printStackTrace();
                    this.res = 0; // avoid leaving it uninitialized
                }
                break;
            default:
                this.res = 0;
                break;
        }
    }


    public void reset() {
        this.operation = null;
        this.operator1 = 0;
        this.operator2 = 0;

    }

    public double getOperator1() {
        return operator1;
    }

    public void setOperator1(double operator1) {
        this.operator1 = operator1;
    }

    public double getOperator2() {
        return operator2;
    }

    public void setOperator2(double operator2) {
        this.operator2 = operator2;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public double getRes() {
        return res;
    }

    public void setRes(double res) {
        this.res = res;
    }
}
