package software.ulpgc.application;

import software.ulpgc.arquitecture.model.Movie;

public interface MovieParser {
    Movie from(String str);
}
