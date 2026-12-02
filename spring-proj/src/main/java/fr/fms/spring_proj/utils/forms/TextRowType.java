package fr.fms.spring_proj.utils.forms;

import fr.fms.spring_proj.utils.InputUtils;

import java.util.Scanner;

public class TextRowType extends FormRow{
    public TextRowType(String name, String question) {
        super(name, question);
    }

    public TextRowType(String name, String question, String currentValue) {
        super(name, question, currentValue);
    }

    @Override
    Object inputValue(Scanner scanner) {
        System.out.println(getQuestion());
        String res = InputUtils.readNonEmptyLine(scanner);
        setCurrentValue(res);
        return res;
    }
}
