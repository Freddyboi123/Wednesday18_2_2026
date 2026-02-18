package app;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieDTO {
    @JsonProperty("original_language")
    private String originalLanguage;

    @JsonProperty("original_title")
    private String originalTitle;

    @JsonProperty("title")
    private String title;

    @JsonProperty("overview")
    private String description;

    @JsonProperty("popularity")
    private double rating;


    @JsonProperty("release_date")
    private LocalDate releaseDate;


    public String GetYearAsString(){
        return this.releaseDate.toString();
    }
}
