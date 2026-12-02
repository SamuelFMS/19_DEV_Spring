package fr.fms.spring_proj.utils.forms;

import fr.fms.spring_proj.utils.InputUtils;

import java.util.Map;
import java.util.Scanner;

public class ListRowType extends FormRow{
    Map<Integer, String> list;

    public ListRowType(String name, String question, Map<Integer, String> list) {
        super(name, question);
        this.list = list;
    }

    public ListRowType(String name, String question, Object currentValue, Map<Integer, String> list) {
        super(name, question, currentValue);
        this.list = list;
    }

    @Override
    Object inputValue(Scanner scanner) {
        while(true){
            for(Map.Entry<Integer, String> el: list.entrySet()){
                System.out.println(el.getKey() + " : " + el.getValue());
            }
            System.out.println(getQuestion());
            int valKey = InputUtils.readInteger(scanner, 0, Integer.MAX_VALUE);
            if(list.containsKey(valKey)){
                setCurrentValue(valKey);
                return valKey;
            }
        }
    }
}
