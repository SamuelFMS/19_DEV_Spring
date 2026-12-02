package fr.fms.spring_proj.utils;

import fr.fms.spring_proj.entities.Category;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListUtils {
    public static Map<Integer, String> listCategoryToMap(List<Category> list) {
        Map<Integer, String> map = new HashMap<>();
        for (Category category : list) {
            map.put(Math.toIntExact(category.getId()), category.getName());
        }
        return map;
    }
}
