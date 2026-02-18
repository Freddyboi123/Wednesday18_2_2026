package app;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MovieService {
    String api_Key = System.getenv("api_key");

    public MovieDTO getMovieByID(ObjectMapper objectMapper, String movieID){
        String url = "https://api.themoviedb.org/3/find/$?external_source=imdb_id&language=en-US&api_key=" + api_Key;
        url = url.replace("$",movieID);

        JsonNode response = getApiData(objectMapper,url);
        JsonNode results = response.findPath("movie_results");
        MovieDTO movieDTO = null;

        try {
            movieDTO =objectMapper.treeToValue(results, MovieDTO[].class)[0];
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return movieDTO;
    }
    public List<MovieDTO> getMovieListBasedOnRatings(ObjectMapper objectMapper, int ratingFloor, int ratingCelling, int pagesWanted){
        String realUrl = "https://api.themoviedb.org/3/discover/movie?include_adult=false&include_video=false&language=en-US&page=€3&sort_by=popularity.desc&vote_average.gte=€1&vote_average.lte=€2&api_key=" + api_Key;
        realUrl = realUrl.replace("€1",String.valueOf(ratingFloor));
        realUrl = realUrl.replace("€2",String.valueOf(ratingCelling));

        List<MovieDTO> movieDTOs = new ArrayList<>();

        for(int i =  0; i < pagesWanted; i++) {
            String SampleUrl = realUrl;
            SampleUrl = SampleUrl.replace("€3",String.valueOf(i+1));
            JsonNode response = getApiData(objectMapper, SampleUrl);
            JsonNode results = response.findPath("results");

            try {
                List<MovieDTO> list = new ArrayList<>();
                list = objectMapper.readValue(
                        results.toString(),
                        new TypeReference<List<MovieDTO>>() {
                        }
                );
                movieDTOs.addAll(list);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
            System.err.println("page printed: " + i);
        }
        return movieDTOs;
    }

    public List<MovieDTO> getByDate(ObjectMapper objectMapper, LocalDate date) {
        String realUrl = "https://api.themoviedb.org/3/discover/movie?include_adult=false&include_video=false&language=en-US&page=1&primary_release_date.gte=€1&sort_by=primary_release_date.asc&api_key=" + api_Key;
        realUrl = realUrl.replace("€1", String.valueOf(date));

        JsonNode response = getApiData(objectMapper, realUrl);
        JsonNode results = response.findPath("results");
        List<MovieDTO> MovieDTOs = new ArrayList<>();
        try {
            MovieDTOs = objectMapper.readValue(
                    results.toString(),
                    new TypeReference<List<MovieDTO>>() {
                    }
            );
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return MovieDTOs;
    }
    public static JsonNode getApiData (ObjectMapper objectMapper, String url){
        try {
            JsonNode node = objectMapper.readTree(new URI(url).toURL());
            System.out.println(node.toPrettyString());
            return node;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
