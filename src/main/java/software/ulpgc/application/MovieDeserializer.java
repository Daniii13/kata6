package software.ulpgc.application;

import software.ulpgc.arquitecture.model.Movie;

public class MovieDeserializer {
    public static Movie fromTsv(String str) {
        return from(str.split("\t"));
    }

    private static Movie from(String[] split) {
        return new Movie(split[2], toInt(split[5]), toInt(split[7]));

    }

    private static int toInt(String str) {
        if(isVoid(str)) return -1;
        return Integer.parseInt(str);
    }

    private static boolean isVoid(String str) {
        return str.equals("\\N");
    }
}
