package com.fms.SalleDeReu.utils.forms;

import com.fms.SalleDeReu.utils.InputUtils;

import java.util.Scanner;

public class EntierRowType extends FormRow{
    private final int max;
    private final int min;

    public EntierRowType(String name, String question, int min, int max) {
        super(name, question);
        this.max = max;
        this.min = min;
    }

    public EntierRowType(String name, String question, Object currentValue,int min, int max) {
        super(name, question, currentValue);
        this.max = max;
        this.min = min;
    }

    @Override
    Object inputValue(Scanner scanner) {
        System.out.println(getQuestion());
        int newValue = InputUtils.readInteger(scanner, min, max);
        setCurrentValue(newValue);
        return newValue;
    }
}
