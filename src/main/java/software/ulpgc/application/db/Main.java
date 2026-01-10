package software.ulpgc.application.db;

import software.ulpgc.application.Desktop;
import software.ulpgc.application.MovieDeserializer;
import software.ulpgc.application.stream.RemoteStore;
import software.ulpgc.arquitecture.model.Movie;
import software.ulpgc.arquitecture.viewmodel.Histogram;
import software.ulpgc.arquitecture.viewmodel.HistogramBuilder;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.stream.Stream;

public class Main {
    private static final File database = new File("movies.db");

    public static void main(String[] args) throws SQLException {
        try (Connection connection = openConnection()) {
            importMovieIfRequired(connection);
            Stream<Movie> movies = new DatabaseStore(connection).movies()
                    .filter(movie -> movie.year() >= 1950)
                    .filter(movie -> movie.year() <= 2000);
            Histogram histogram = HistogramBuilder.with(movies)
                    .title("Movies from 1950 to 2000")
                    .x("Year")
                    .y("Movies")
                    .legend("Number of movies")
                    .use(Movie::year);
            Desktop.create().display(histogram).setVisible(true);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private static void importMovieIfRequired(Connection connection) throws SQLException {
        if (database.length() > 0) return;
        new DatabaseRecorder(connection).put(new RemoteStore(MovieDeserializer::fromTsv).movies());
    }

    private static Connection openConnection() throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database.getAbsolutePath());
        connection.setAutoCommit(false);
        return connection;
    }
}