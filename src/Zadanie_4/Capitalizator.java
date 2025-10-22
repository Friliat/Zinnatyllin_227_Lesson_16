package Zadanie_4;

import java.util.Locale;

public class Capitalizator {
    public String capitalize(String str) {
        str = str.substring(0,1).toUpperCase() + str.substring(1);
        return str;
    }
}

