package com.fms.SalleDeReu.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class ListUtils {
    public static <T> Map<Integer, String> convertListToMap(List<T> maListe, Function<T, Integer> keyMapper, Function<T, String> valueMapper) {
        Map<Integer, String> result = new HashMap<>();
        for(T ma : maListe) {
            result.put(keyMapper.apply(ma), valueMapper.apply(ma));
        }
        return result;
    }
}
