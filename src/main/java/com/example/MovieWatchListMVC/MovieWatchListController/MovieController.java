package com.example.MovieWatchListMVC.MovieWatchListController;

import com.example.MovieWatchListMVC.Model.Movie;
import com.example.MovieWatchListMVC.Service.DatabaseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class MovieController {

    @Autowired
    DatabaseService databaseService;

    @GetMapping("/watchlistItemForm")
    public ModelAndView showWatchList(@RequestParam(required = false) Integer id){

        String viewName= "watchlistItemForm";
        HashMap<String,Object> model = new HashMap<>();

        if(id==null) {
            model.put("watchlistItem",new Movie());       // map with empty object of movie
        }
        else {
            model.put("watchlistItem",databaseService.getMovieById(id));
        }
        return new ModelAndView(viewName,model);
    }

    @PostMapping("/watchlistItemForm")
    // mapping this watchlistItemForm with command object i.e watchlistItem
    // if we pass movie then we need to use ModelAttribute until we need to set variable name same that is movie at above place at place of watchlistItem and also in html form
    public ModelAndView submitWatchlistItemForm(@Valid @ModelAttribute("watchlistItem") Movie movie  , BindingResult bindingResult){     // it is for catch the error i.e BindingResult

        if(bindingResult.hasErrors()){
            // if error are there let redisplay the page and user need to enter again
            return new ModelAndView("watchlistItemForm");
        }
       if(movie.getId()==null) databaseService.create(movie);

       else databaseService.update(movie, movie.getId());

       RedirectView rd = new RedirectView();
        rd.setUrl("/watchlist");
        return new ModelAndView(rd);
    }

    @GetMapping("/watchlist")
    public ModelAndView getWatchlist(@RequestParam(required = false) Integer id){
        String viewName = "watchlist";

        if(id!=null){
            databaseService.deleteById(id);

        }
        Map<String,Object> model = new HashMap<>();
        List<Movie> movieList = databaseService.getAllMovie();
        model.put("watchlistRows",movieList);
        model.put("noofmovies",movieList.size());
        return new ModelAndView(viewName,model);
    }

    @GetMapping("/home")
    public ModelAndView homePage(){
        return new ModelAndView("home");
    }

    @GetMapping("/index")
    public ModelAndView watchlistApp(){
        return new ModelAndView("index");
    }

}
