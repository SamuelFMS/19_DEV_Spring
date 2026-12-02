package fr.fms.spring_proj.utils.forms;

import fr.fms.spring_proj.utils.InputUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Form {
    private final List<FormRow> rows;

    public Form(List<FormRow> rows) {
        this.rows = rows;
    }
    public Form(FormRow... rows) {
        this.rows = List.of(rows);
    }

    public Map<String, Object> create(Scanner scanner){
        Map<String, Object> res  = new HashMap<>();
        for (FormRow row : rows) {
            res.put(row.getName(), row.inputValue(scanner));
        }
        return res;
    }

    public Map<String, Object> edit(Scanner scanner){
        boolean editing = true;
        Map<String, Object> res  = new HashMap<>();
        while (editing){
            for (int i = 1; i <= rows.size(); i++) {
                System.out.print(i + "- ");
                rows.get(i-1).displayEdit();
                System.out.println();
            }
            int input = InputUtils.readInteger(scanner, 0, rows.size());
            if (input == 0) {
                editing = false;
            }
            else {
                res.put(rows.get(input-1).getName(), rows.get(input-1).inputValue(scanner));
            }
        }
        return res;
    }
}
