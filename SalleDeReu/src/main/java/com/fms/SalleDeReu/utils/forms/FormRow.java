package com.fms.SalleDeReu.utils.forms;

import lombok.Getter;
import lombok.Setter;

import java.util.Scanner;

public abstract class FormRow {
    @Getter
    private String question;
    @Getter
    private String name;
    @Getter @Setter
    private Object currentValue;
    abstract Object inputValue(Scanner scanner);
    void displayEdit() {
        System.out.print(name + " (" + currentValue + ")" );
    }

    public FormRow(String name, String question) {
        this.name = name;
        this.question = question;
    }

    public FormRow(String name, String question, Object currentValue) {
        this.question = question;
        this.name = name;
        this.currentValue = currentValue;
    }
}
