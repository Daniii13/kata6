package software.ulpgc.application.stream;


import software.ulpgc.application.Desktop;
import software.ulpgc.application.MovieDeserializer;
import software.ulpgc.arquitecture.model.Movie;
import software.ulpgc.arquitecture.viewmodel.Histogram;
import software.ulpgc.arquitecture.viewmodel.HistogramBuilder;

import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        Desktop.create().display(histogram()).setVisible(true);
    }

    private static Histogram histogram() {
        return HistogramBuilder
                .with(movie()).title("Movies per year").x("Year").y("Count").legend("Movies").use(Movie::year);
    }

    private static Stream<Movie> movie() {
        return new RemoteStore(MovieDeserializer::fromTsv).movies().limit(1300);
    }
}
