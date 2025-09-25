package com.example.MovieWatchListMVC.Service;

import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RatingService {

    String url = "https://www.omdbapi.com/?t=";
    String key = "&apikey=fa09fe04";

    public String getMovieRating(String title){
     // try to fetch the api by calling api
        try{
            RestTemplate restTemplate = new RestTemplate();
            // Api url + title
            ResponseEntity<ObjectNode> responseEntity= restTemplate.getForEntity( url + title.trim() + key , ObjectNode.class);

            // Extract body of Json Object from response object i.e responseEntity

            ObjectNode jsonObject = responseEntity.getBody();

            return jsonObject.path("imdbRating").asText();
        }catch (Exception e){
            System.out.println("Server down or Movie not present " + e.getMessage());
            return  null;
        }

    }
}
