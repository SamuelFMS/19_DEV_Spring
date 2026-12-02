package fr.fms.spring_proj.utils.forms;

import fr.fms.spring_proj.utils.InputUtils;

import java.util.Scanner;

public class MoneyRowType extends FormRow {
    public MoneyRowType(String name, String question) {
        super(name, question);
    }

    public MoneyRowType(String name, String question, double currentValue) {
        super(name, question, currentValue);
    }

    @Override
    Object inputValue(Scanner scanner) {
        System.out.println(getQuestion());
        String stringPrice = InputUtils.readMatchingRegex(scanner, "^[0-9]+(.)?[0-9]?[0-9]?$", "Veuillez entrer un nombre ex: 5000.55");
        setCurrentValue(Double.valueOf(stringPrice));
        return Double.valueOf(stringPrice);
    }
}
