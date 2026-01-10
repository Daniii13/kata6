package software.ulpgc.arquitecture.io;

import software.ulpgc.arquitecture.model.Movie;

import java.util.stream.Stream;

public interface Recorder {
    void put(Stream<Movie> movies);
}
