package com.fms.SalleDeReu.utils.forms;

import com.fms.SalleDeReu.utils.InputUtils;

import java.time.LocalTime;
import java.util.Scanner;

public class LocalTimeRowType extends FormRow {
    public LocalTimeRowType(String name, String question) {
        super(name, question);
    }

    public LocalTimeRowType(String name, String question, Object currentValue) {
        super(name, question, currentValue);
    }

    @Override
    Object inputValue(Scanner scanner) {
        System.out.println(getQuestion());
        LocalTime localTime = InputUtils.readLocalTime(scanner);
        setCurrentValue(localTime);
        return localTime;
    }
}
