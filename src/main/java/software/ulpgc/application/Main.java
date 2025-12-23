package software.ulpgc.application;

import software.ulpgc.arquitecture.io.RemoteMovieLoader;
import software.ulpgc.arquitecture.model.Movie;
import software.ulpgc.arquitecture.viewmodel.Histogram;
import software.ulpgc.arquitecture.viewmodel.HistogramBuilder;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Movie> movies = new RemoteMovieLoader().loadAll();
        Histogram histogram = new HistogramBuilder(movie -> (movie.year() / 10) * 10).buildWith(movies);
        for (int bin : histogram) {
            System.out.println(bin + ": " + histogram.count(bin));
        }
    }
}
