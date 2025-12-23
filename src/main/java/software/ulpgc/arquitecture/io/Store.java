package software.ulpgc.arquitecture.io;

import software.ulpgc.arquitecture.model.Movie;

import java.util.List;
import java.util.stream.Stream;

public interface Store {
    Stream<Movie> movies();
}
