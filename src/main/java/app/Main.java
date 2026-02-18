package app;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.w3c.dom.ls.LSOutput;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.List;

public class Main {

    private static String api_Key = System.getenv("api_key");

    public static void main(String[] args) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

        MovieService movieService = new MovieService();
//        MovieDTO movie = movieService.getMovieByID(mapper,"tt0164756");
//        System.out.println(movie);

//        List<MovieDTO> movies = movieService.getMovieListBasedOnRatings(mapper,9,10,3);
//        for (MovieDTO movieDTO : movies) {
//            System.out.println(movieDTO);
//        }

        List<MovieDTO> movies = movieService.getByDate(mapper,LocalDate.of(2000,11,28));
        for (MovieDTO movieDTO : movies) {
            System.out.println(movieDTO);
        }

    }

}