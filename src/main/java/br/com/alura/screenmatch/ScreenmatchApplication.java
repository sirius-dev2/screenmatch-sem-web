package br.com.alura.screenmatch;

import br.com.alura.screenmatch.model.SerieData;
import br.com.alura.screenmatch.service.ApiClient;
import br.com.alura.screenmatch.service.DataConverter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var apiClient= new ApiClient();
        var json = apiClient.getData("https://www.omdbapi.com/?T=seu-filme&apikey=sua-chave");
        System.out.println("Json: " + json);
        DataConverter dataConverter = new DataConverter();
        SerieData serie = dataConverter.getData(json, SerieData.class);
        System.out.println("OMDBSerie: " + serie);
    }
}
