package br.com.alura.screenmatch.model;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// @JsonAlias("") é equivalente ao @SerializedName("")
// @JsonProperty("") serve para desserialização e serialização
@JsonIgnoreProperties(ignoreUnknown = true)
public record SerieData(String title,
                        Integer totalSeasons,
                        @JsonAlias("imdbRating") String rating) {

}
