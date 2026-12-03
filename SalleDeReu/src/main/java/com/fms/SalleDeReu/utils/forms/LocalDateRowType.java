package com.fms.SalleDeReu.utils.forms;

import com.fms.SalleDeReu.utils.InputUtils;

import java.time.LocalDate;
import java.util.Scanner;

public class LocalDateRowType extends FormRow {

    public LocalDateRowType(String name, String question) {
        super(name, question);
    }

    public LocalDateRowType(String name, String question, Object currentValue) {
        super(name, question, currentValue);
    }

    @Override
    Object inputValue(Scanner scanner) {
        System.out.println(getQuestion());
        LocalDate localDate = InputUtils.readLocalDate(scanner);
        setCurrentValue(localDate);
        return localDate;
    }
}
