package com.example.calculatrice;

import android.util.Log;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.HashMap;
import java.util.Objects;

public class CalculatorViewModel extends ViewModel {


    MutableLiveData<String> operation = new MutableLiveData<>();
    MutableLiveData<String> res = new MutableLiveData<>();

    private boolean isLastSaisieOperator = false;

    private String op1 = "";

    private String op2 = "";

    private CalculatorModel model;

    public CalculatorViewModel() {
         model = new CalculatorModel();
    }

    public void calculate(){

        model.setOperator1(Double.parseDouble(op1));
        model.setOperator2(Double.parseDouble(op2));
        model.setOperation(operation.getValue());
        model.calculate();

        /*
        Log.d(" Operation : ", model.getOperation());
        Log.d(" OP1 : ",String.valueOf(model.getOperator1()));
        Log.d(" OP2 : ",String.valueOf(model.getOperator2()));
        Log.d("PRES",String.valueOf(model.getRes()));
        */

        Log.d("TEST PERSO : ",""+ (5.0 == 5));
        Log.d("TEST PERSO 2 : ",""+ (model.getRes()));
        Log.d("TEST PERSO 3 : ",""+ Math.floor(model.getRes()));

        if(model.getRes() ==Math.floor(model.getRes()))
            this.res.setValue(Integer.valueOf((int) model.getRes()).toString());
        else
            this.res.setValue(String.valueOf(model.getRes()));

        op1= String.valueOf(model.getRes());
        op2= "";
    }


    public void reset() {
        this.res.setValue("");
        this.op1 = "";
        this.op2 = "";
        isLastSaisieOperator = false;
        this.model.reset();
    }

    public boolean isLastSaisieOperator() {
        return isLastSaisieOperator;
    }

    public void setLastSaisieOperator(boolean lastSaisieOperator) {
        isLastSaisieOperator = lastSaisieOperator;
    }

    public String getOp1() {
        return op1;
    }

    public void setOp1(String op1) {
        this.op1 = op1;
    }

    public String getOp2() {
        return op2;
    }

    public void setOp2(String op2) {
        this.op2 = op2;
    }
}
